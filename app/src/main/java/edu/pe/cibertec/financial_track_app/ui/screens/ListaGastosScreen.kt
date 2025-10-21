package edu.pe.cibertec.financial_track_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import edu.pe.cibertec.financial_track_app.data.local.entity.GastoEntity
import edu.pe.cibertec.financial_track_app.ui.viewmodel.GastoViewModel
import kotlinx.coroutines.launch

// 🎨 Colores del tema
val CardGreen = Color(0xFF243B32)
val RedAmount = Color(0xFFFF6B6B)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaGastosScreen(
    navController: NavController,
    viewModel: GastoViewModel
) {
    val gastos by viewModel.gastos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    val totalGastos = gastos.sumOf { it.monto }

    var gastoSeleccionado by remember { mutableStateOf<GastoEntity?>(null) }
    val sheetState = rememberModalBottomSheetState()
    val coroutineScope = rememberCoroutineScope()
    var mostrarSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Mis Gastos",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreen
                ),
                actions = {
                    IconButton(
                        onClick = { navController.navigate("registrar_gasto") },
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(40.dp)
                            .background(LightGreen, CircleShape)
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = "Agregar Gasto",
                            tint = DarkGreen
                        )
                    }
                }
            )
        },
        containerColor = DarkGreen
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                isLoading -> CircularProgressIndicator(
                    Modifier.align(Alignment.Center),
                    color = LightGreen
                )
                error != null -> Text(
                    "❌ Error: $error",
                    Modifier.align(Alignment.Center),
                    color = Color.White
                )
                gastos.isEmpty() -> Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "No hay gastos registrados",
                        color = Color.White.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.navigate("registrar_gasto") },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightGreen,
                            contentColor = DarkGreen
                        )
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Agregar Primer Gasto")
                    }
                }
                else -> Column(
                    modifier = Modifier.fillMaxSize()
                ) {

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(gastos) { gasto ->
                            GastoItem(
                                gasto = gasto,
                                onClick = {
                                    gastoSeleccionado = gasto
                                    mostrarSheet = true
                                }
                            )
                        }

                        item {
                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(CardGreen)
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Total:",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "-$${String.format("%.2f", totalGastos)}",
                            color = RedAmount,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }

    if (mostrarSheet && gastoSeleccionado != null) {
        ModalBottomSheet(
            onDismissRequest = { mostrarSheet = false },
            sheetState = sheetState,
            containerColor = CardGreen
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(
                    "Acciones",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                // 🗑 Eliminar gasto
                Button(
                    onClick = {
                        coroutineScope.launch {
                            viewModel.eliminarGasto(gastoSeleccionado!!)
                            mostrarSheet = false
                            gastoSeleccionado = null
                            SnackbarHostState().showSnackbar("🗑 Gasto eliminado")
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = RedAmount),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Eliminar")
                }

                // ✕ Cancelar
                OutlinedButton(
                    onClick = { mostrarSheet = false },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Icon(Icons.Default.Close, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Cancelar")
                }
            }
        }
    }
}

@Composable
fun GastoItem(
    gasto: GastoEntity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardGreen
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono y detalles
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(MediumGreen, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = getCategoryIcon(gasto.categoriaId),
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = gasto.descripcion ?: "Sin descripción",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = gasto.fecha,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }

            // 💵 Monto
            Text(
                text = "-$${String.format("%.2f", gasto.monto)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = RedAmount
            )
        }
    }
}

@Composable
fun getCategoryIcon(categoryId: Int): String {
    return when (categoryId) {
        1 -> "🍽"
        2 -> "🚌"
        3 -> "🎬"
        4 -> "🏠"
        5 -> "💊"
        6 -> "☕"
        7 -> "🛒"
        8 -> "📦"
        else -> "❓"
    }
}
