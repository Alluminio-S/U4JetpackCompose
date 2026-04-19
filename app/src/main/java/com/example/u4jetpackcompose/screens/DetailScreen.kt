package com.example.u4jetpackcompose.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.u4jetpackcompose.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contenido del Blog", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.Start
        ) {
            // Título
            Text(
                text = "Colibríes: Joyas Aladas de la Naturaleza",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2E7D32),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Imagen Principal - Cambiada a Fit para evitar cortes
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.Black.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.colibri_detalle),
                    contentDescription = "Imagen principal",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Texto completo inicial
            Text(
                text = "Los colibríes pertenecen a la familia Trochilidae y son exclusivos de América. Son conocidos por su metabolismo extremadamente alto y por ser los únicos pájaros que pueden volar hacia atrás.\n\n" +
                        "Existen más de 300 especies, variando desde el colibrí abeja (el ave más pequeña del mundo) hasta el colibrí gigante. Sus colores iridiscentes no se deben a pigmentos en sus plumas, sino a la estructura de estas que refleja la luz de manera similar a un prisma.\n\n" +
                        "En el ecosistema, son polinizadores fundamentales. Al alimentarse del néctar de las flores, transportan el polen de una a otra, permitiendo la reproducción de muchas especies vegetales que dependen exclusivamente de ellos.\n\n" +
                        "Ver un colibrí en el jardín no solo es un deleite visual por sus movimientos fluidos y rápidos, sino que también es señal de un ecosistema saludable y biodiverso.",
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 28.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Especies comunes en México",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Lista de especies
            val especies = listOf(
                EspecieColibri(
                    "Colibrí Berilo",
                    "Se encuentra en el oeste y centro de México. Destaca por su color verde metálico brillante y rabadilla canela.",
                    R.drawable.colibri_berilo
                ),
                EspecieColibri(
                    "Colibrí Garganta Rubí",
                    "Se encuentra en el este de México durante su migración. Destaca por la mancha roja brillante en la garganta de los machos.",
                    R.drawable.colibri_rubi
                ),
                EspecieColibri(
                    "Colibrí Corona Azul",
                    "Se encuentra en el sur de México y la Península de Yucatán. Destaca por su frente y corona de color azul violeta.",
                    R.drawable.colibri_azul
                ),
                EspecieColibri(
                    "Colibrí Magnífico",
                    "Se encuentra en las zonas montañosas de México. Es uno de los más grandes; destaca por su pecho verde esmeralda y corona violeta.",
                    R.drawable.colibri_duque
                ),
                EspecieColibri(
                    "Colibrí Cola Pinta",
                    "Se encuentra en el centro y sur de México (Oaxaca y Guerrero). Destaca por las manchas blancas en su cola.",
                    R.drawable.colibri_pinta
                )
            )

            especies.forEach { especie ->
                Text(
                    text = "${especie.nombre}: ${especie.descripcion}",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp) // Aumenté un poco la altura para que respire mejor
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = especie.imagenResId),
                        contentDescription = especie.nombre,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit // CAMBIADO A FIT PARA QUE NO SE CORTE LA CABEZA
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

data class EspecieColibri(val nombre: String, val descripcion: String, val imagenResId: Int)