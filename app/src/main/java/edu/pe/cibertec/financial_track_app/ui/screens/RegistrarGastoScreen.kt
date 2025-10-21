package edu.pe.cibertec.financial_track_app.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import edu.pe.cibertec.financial_track_app.data.local.entity.CategoriaEntity
import edu.pe.cibertec.financial_track_app.ui.viewmodel.GastoViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

val DarkGreen = Color(0xFF1B3A2F)
val MediumGreen = Color(0xFF2D4A3E)
val LightGreen = Color(0xFF6FCF97)
val TextGray = Color(0xFFB0B0B0)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrarGastoScreen(
    navController: NavController,
    viewModel: GastoViewModel
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var monto by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf(SimpleDateFormat("dd/MM/yyyy").format(Date())) }
    var categoriaSeleccionada by remember { mutableStateOf<CategoriaEntity?>(null) }

    val categorias by viewModel.categorias.collectAsState(initial = emptyList())
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarHostStateTop = remember { SnackbarHostState() }

    fun getColorFromString(colorName: String): Color {
        return when (colorName.lowercase()) {
            "verde" -> Color(0xFF4CAF50)
            "azul" -> Color(0xFF2196F3)
            "púrpura", "purpura" -> Color(0xFF9C27B0)
            "rojo" -> Color(0xFFE53935)
            "café", "cafe" -> Color(0xFF795548)
            "naranja" -> Color(0xFFFF9800)
            "gris" -> Color(0xFF9E9E9E)
            else -> Color(0xFFFF9800)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Registrar Nuevo Gasto",
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreen
                )
            )
        },
        snackbarHost = {
            Box(modifier = Modifier.fillMaxSize()) {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier
                        .align(androidx.compose.ui.Alignment.BottomCenter)
                        .padding(bottom = 80.dp)
                ) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = LightGreen,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                SnackbarHost(
                    hostState = snackbarHostStateTop,
                    modifier = Modifier
                        .align(androidx.compose.ui.Alignment.TopCenter)
                        .padding(top = 16.dp)
                ) { data ->
                    val message = data.visuals.message
                    val categoriaMatch = Regex("\\[(.+?)\\]").find(message)
                    val categoriaNombre = categoriaMatch?.groupValues?.get(1)
                    val categoria = categorias.find { it.nombre == categoriaNombre }
                    val backgroundColor = getColorFromString(categoria?.color ?: "Naranja")

                    Snackbar(
                        snackbarData = data,
                        containerColor = backgroundColor,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }
        },
        containerColor = DarkGreen
    ) { padding ->

        val calendar = Calendar.getInstance()
        val datePickerDialog = remember {
            DatePickerDialog(
                context,
                { _, year, month, day ->
                    fecha = "%02d/%02d/%04d".format(day, month + 1, year)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
        }

        val focusManager = LocalFocusManager.current

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Text("Monto", color = Color.White)
            OutlinedTextField(
                value = monto,
                onValueChange = { monto = it },
                placeholder = { Text("$0.00", color = TextGray) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = LightGreen,
                    unfocusedBorderColor = MediumGreen,
                    cursorColor = LightGreen,
                    focusedContainerColor = MediumGreen,
                    unfocusedContainerColor = MediumGreen
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Text("Descripción (opcional)", color = Color.White)
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                placeholder = { Text("Ej. Café con amigos", color = TextGray) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = LightGreen,
                    unfocusedBorderColor = MediumGreen,
                    cursorColor = LightGreen,
                    focusedContainerColor = MediumGreen,
                    unfocusedContainerColor = MediumGreen
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Text("Fecha", color = Color.White)
            OutlinedTextField(
                value = fecha,
                onValueChange = {},
                singleLine = true,
                readOnly = true,
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledTextColor = Color.White,
                    disabledBorderColor = MediumGreen,
                    disabledContainerColor = MediumGreen
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        focusManager.clearFocus()
                        datePickerDialog.show()
                    },
                interactionSource = remember { MutableInteractionSource() },
                shape = RoundedCornerShape(12.dp)
            )

            Text("Categoría", color = Color.White)
            var expanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = categoriaSeleccionada?.let {
                        "${it.nombreIcono} ${it.nombre} - Límite: $${String.format("%.2f", it.limiteMensual)}"
                    } ?: "Seleccionar categoría",
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = if (categoriaSeleccionada == null) TextGray else Color.White,
                        focusedBorderColor = LightGreen,
                        unfocusedBorderColor = MediumGreen,
                        focusedContainerColor = MediumGreen,
                        unfocusedContainerColor = MediumGreen,
                        focusedTrailingIconColor = LightGreen,
                        unfocusedTrailingIconColor = TextGray
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier
                        .background(MediumGreen)
                        .fillMaxWidth()
                ) {
                    categorias.forEach { categoria ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    "${categoria.nombreIcono} ${categoria.nombre} - Límite: $${String.format("%.2f", categoria.limiteMensual)}",
                                    color = Color.White
                                )
                            },
                            onClick = {
                                categoriaSeleccionada = categoria
                                expanded = false
                            },
                            colors = MenuDefaults.itemColors(
                                textColor = Color.White
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (monto.isBlank() || monto.toDoubleOrNull() == null || monto.toDouble() <= 0) {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar(
                                "⚠️ El monto debe ser mayor a 0",
                                duration = SnackbarDuration.Short
                            )
                        }
                        return@Button
                    }
                    if (categoriaSeleccionada == null) {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar(
                                "⚠️ Debe seleccionar una categoría",
                                duration = SnackbarDuration.Short
                            )
                        }
                        return@Button
                    }

                    coroutineScope.launch {
                        val totalMes = viewModel.getTotalMesPorCategoria(categoriaSeleccionada!!.id)
                        val nuevoTotal = totalMes + monto.toDouble()

                        viewModel.insertarGasto(
                            monto = monto.toDouble(),
                            descripcion = if (descripcion.isBlank()) null else descripcion,
                            fecha = fecha,
                            categoriaId = categoriaSeleccionada!!.id
                        )

                        // ✅ Combinar mensajes en uno solo
                        val mensaje = if (nuevoTotal > categoriaSeleccionada!!.limiteMensual) {
                            "⚠️ Has excedido el límite de [${categoriaSeleccionada!!.nombre}]: $nuevoTotal de ${categoriaSeleccionada!!.limiteMensual}"
                        } else {
                            "✅ Gasto guardado correctamente"
                        }

                        snackbarHostState.showSnackbar(
                            message = mensaje,
                            duration = SnackbarDuration.Short
                        )

                        monto = ""
                        descripcion = ""
                        fecha = SimpleDateFormat("dd/MM/yyyy").format(Date())
                        categoriaSeleccionada = null

                        navController.popBackStack()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LightGreen,
                    contentColor = DarkGreen
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Guardar Gasto", fontWeight = FontWeight.Bold)
            }
        }
    }
}
