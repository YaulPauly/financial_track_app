package edu.pe.cibertec.financial_track_app

import androidx.compose.foundation.layout.padding
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.pe.cibertec.financial_track_app.ui.screens.ListaGastosScreen
import edu.pe.cibertec.financial_track_app.ui.screens.RegistrarGastoScreen
import edu.pe.cibertec.financial_track_app.ui.theme.FinancialTrackTheme
import edu.pe.cibertec.financial_track_app.ui.viewmodel.GastoViewModel
import edu.pe.cibertec.financial_track_app.ui.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Obtenemos la instancia del Application para acceder a los repositorios
        val app = application as FinanzasApplication

        // Creamos el ViewModelFactory con nuestros repositorios
        val viewModelFactory = ViewModelFactory(
            gastoRepository = app.gastoRepository,
            categoriaRepository = app.categoriaRepository
        )

        setContent {
            FinancialTrackTheme {
                // Creamos nuestro ViewModel
                val gastoViewModel: GastoViewModel = viewModel(factory = viewModelFactory)

                // Creamos el NavController para la navegación
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "lista_gastos",
                        modifier = Modifier.padding(innerPadding) // 👈 usarlo aquí
                    ) {
                        composable("lista_gastos") {
                            ListaGastosScreen(
                                navController = navController,
                                viewModel = gastoViewModel
                            )
                        }

                        composable("registrar_gasto") {
                            RegistrarGastoScreen(
                                navController = navController,
                                viewModel = gastoViewModel
                            )
                        }
                    }
                }

            }
        }
    }
}
