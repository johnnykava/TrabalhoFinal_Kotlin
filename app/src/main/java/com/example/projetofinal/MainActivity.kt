package com.example.projetofinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projetofinal.data.DatabaseProvider
import com.example.projetofinal.model.CotacaoDolar
import com.example.projetofinal.ui.theme.ProjetoFinalTheme
import kotlinx.coroutines.flow.Flow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProjetoFinalTheme {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "tela_principal") {
        composable("tela_principal") { TelaPrincipal(navController) }

        // Substitua os comentários abaixo pelas suas telas reais
        composable("tela_receitas") { /* TODO: Tela de cadastrar/listar receitas */ }
        composable("tela_despesas") { /* TODO: Tela de cadastrar/listar despesas */ }
        composable("tela_meta") { /* TODO: Tela de metas de poupança */ }
    }
}
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun TelaPrincipal(navController: NavController) {
    // obtém o DB de forma segura a partir do contexto
    val context = LocalContext.current
    val db = remember { DatabaseProvider.getDatabase(context) }

    // lembre: seus DAOs devem ter os métodos listar() retornando Flow<List<...>>
    val receitasFlow: Flow<List<com.example.projetofinal.model.Receita>> =
        remember { db.receitaDao().listar() }

    val despesasFlow: Flow<List<com.example.projetofinal.model.Despesa>> =
        remember { db.despesaDao().listar() }

    // Para cotação, eu uso o DAO que retorna a última cotação como Flow<CotacaoDolar?>
    // (conforme o CotacaoDolarDao que criamos antes: obterUltimaCotacao()).
    val cotacaoFlow: Flow<CotacaoDolar?> = remember {
        try {
            db.cotacaoDolarDao().obterUltimaCotacao()
        } catch (e: Throwable) {
            // fallback: criar um Flow que emite null caso o método não exista (segurança)
            kotlinx.coroutines.flow.flowOf(null)
        }
    }

    // Collect flows into compose state
    val receitas by receitasFlow.collectAsState(initial = emptyList())
    val despesas by despesasFlow.collectAsState(initial = emptyList())
    val ultimaCotacao by cotacaoFlow.collectAsState(initial = null)

    val totalReceitas = remember(receitas) { receitas.sumOf { it.valor } }
    val totalDespesas = remember(despesas) { despesas.sumOf { it.valor } }
    val cotacaoValor = remember(ultimaCotacao) { ultimaCotacao?.valor_dolar ?: 0.0 }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Banquinho",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    Text(
                        text = "US$ ${"%.2f".format(cotacaoValor)}",
                        modifier = Modifier.padding(end = 16.dp),
                        fontSize = 16.sp
                    )
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título grande (igual ao que você pediu)
            Text(
                text = "Bem-vindo ao Banquinho!",
                textAlign = TextAlign.Center,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp)
            )

            // Card com Totais
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Total de Receitas: R$ ${"%.2f".format(totalReceitas)}", fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Total de Despesas: R$ ${"%.2f".format(totalDespesas)}", fontSize = 18.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Saldo: R$ ${"%.2f".format(totalReceitas - totalDespesas)}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Botões
            Button(
                onClick = { navController.navigate("tela_receitas") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Text("Cadastrar Receita")
            }

            Button(
                onClick = { navController.navigate("tela_despesas") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Text("Cadastrar Despesa")
            }

            Button(
                onClick = { navController.navigate("tela_meta") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Text("Metas de Poupança")
            }
        }
    }
}
