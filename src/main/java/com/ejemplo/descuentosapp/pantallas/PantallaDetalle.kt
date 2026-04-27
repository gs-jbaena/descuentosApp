package com.ejemplo.descuentosapp.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ejemplo.descuentosapp.data.RepositorioDescuentos
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalle(
    idDescuento: Int,
    onVolver: () -> Unit
) {

    val descuento = remember(idDescuento) {
        RepositorioDescuentos.descuentos.firstOrNull {
            it.id == idDescuento
        }
    }

    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var cantidad by remember { mutableIntStateOf(0) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },

        topBar = {
            TopAppBar(
                title = {
                    Text(descuento?.nombre ?: "Detalle")
                },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        },

        floatingActionButton = {

            if (descuento != null) {

                ExtendedFloatingActionButton(
                    onClick = {
                        cantidad++

                        scope.launch {
                            snackbar.showSnackbar(
                                "Agregado al carrito"
                            )
                        }
                    },
                    icon = {
                        Icon(Icons.Default.ShoppingCart, null)
                    },
                    text = {
                        Text("Agregar ($cantidad)")
                    }
                )
            }
        }

    ) { padding ->

        when (descuento) {

            null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Producto no encontrado")
                }
            }

            else -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(
                            rememberScrollState()
                        )
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.primaryContainer
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                descuento.emoji,
                                fontSize = 70.sp
                            )

                            Text(descuento.categoria)
                            Text("${descuento.porcentaje}% OFF")
                        }
                    }

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            descuento.nombre,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(descuento.descripcion)

                        Spacer(Modifier.height(16.dp))

                        ElevatedCard {

                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                Text("Resumen de precio")

                                Spacer(Modifier.height(12.dp))

                                FilaPrecio(
                                    "Original",
                                    descuento.precioOriginal
                                )

                                FilaPrecio(
                                    "Ahorro",
                                    descuento.ahorro
                                )

                                Divider()

                                FilaPrecio(
                                    "Final",
                                    descuento.precioConDescuento
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        if (descuento.tiempoRestante.isNotEmpty()) {

                            OutlinedCard {

                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text("⏰ Oferta limitada")
                                    Text(
                                        "Termina en ${descuento.tiempoRestante}"
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(90.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun FilaPrecio(
    etiqueta: String,
    valor: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        Text(etiqueta)
        Text(valor)
    }
}