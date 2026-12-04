package com.example.appsalud.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appsalud.R
import com.example.appsalud.StoreBoarding
import com.example.appsalud.components.VerdeSalud
import com.example.appsalud.model.PageData
import com.example.appsalud.navigation.Routes
import kotlinx.coroutines.launch

@Composable
fun OnBoardingView(navController: NavController)
{
    val context = LocalContext.current
    val store = StoreBoarding(context)
    val scope = rememberCoroutineScope()

    val items = listOf(
        PageData(
            image = R.drawable.vendas,
            title = "Controla tu Salud",
            description = "Lleva un registro diario del estado integral de tu cuerpo."
        ),
        PageData(
            image = R.drawable.estetoscopio,
            title = "Historial Detallado",
            description = "Consulta y edita tus registros cuando lo necesites."
        ),
        PageData(
            image = R.drawable.maletin_medico,
            title = "Comienza Ahora",
            description = "Todo listo para empezar a cuidar de ti."
        )
    )

    val pagerState = rememberPagerState(pageCount = { items.size })
    val colorBoton = ButtonDefaults.buttonColors(
        containerColor = VerdeSalud,
        contentColor = Color.Black
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White,
        contentColor = Color.Black
    )
    {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = items[page].image),
                        contentDescription = items[page].title,
                        modifier = Modifier.size(240.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = items[page].title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = items[page].description,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = Color.DarkGray
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                repeat(items.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (isSelected) 12.dp else 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (isSelected) VerdeSalud else Color.LightGray
                            )
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if(pagerState.currentPage < items.lastIndex)
                {
                    TextButton(
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(items.lastIndex)
                            }
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = Color.DarkGray)
                    )
                    {
                        Text("Saltar")
                    }

                    Button(
                        colors = colorBoton,
                        onClick = {
                            scope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        }
                    )
                    {
                        Text("Siguiente")
                    }
                }
                else
                {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        colors = colorBoton,
                        onClick = {
                            scope.launch {
                                store.saveBoarding(true)
                                navController.navigate(Routes.HOME)
                                {
                                    popUpTo(Routes.ONBOARDING) { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        }
                    )
                    {
                        Text("Finalizar")
                    }
                }
            }
        }
    }
}
