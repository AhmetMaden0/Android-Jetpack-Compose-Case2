package com.example.enerjisaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.enerjisaapp.ui.theme.EnerjisaAppTheme
import com.example.enerjisaapp.ui.theme.hind
import androidx.compose.ui.text.buildAnnotatedString
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import android.util.Log
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EnerjisaAppTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = Screen.Home.route) {
                    composable(Screen.Home.route) {
                        Fatura(navController) // NavController parametresi
                    }
                    composable(Screen.Evim.route) {
                        EvimScreen(navController)
                    }
                    composable(Screen.Isyerim.route) {
                        IsyerimScreen(navController)
                    }
                    composable(Screen.Validation.route) {
                        Validation()
                    }
                }
            }
        }

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Fatura(navController: NavController) {

    val context = LocalContext.current

    val viewModel: InvoiceViewModel = viewModel(
        factory = InvoiceViewModelFactory(context)
    )

    val contracts by viewModel.contracts.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val totalPrice by viewModel.totalPrice.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "FATURA LİSTESİ",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            fontFamily = hind,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.W600,
                            lineHeight = 22.sp
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(88.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFCEE50),
                                Color(0xFFEEA540)
                            )
                        )
                    ),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color(0xFFEEA540))
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier
                            .width(400.dp)
                            .height(150.dp)
                            .padding(top = 40.dp, start = 30.dp, end = 30.dp)
                            .shadow(
                                elevation = 10.dp,
                                shape = RoundedCornerShape(10.dp),
                                clip = false
                            ),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFFFF))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.info),
                                contentDescription = "Bilgi İkonu",
                                modifier = Modifier
                                    .size(24.dp)
                                    .align(Alignment.TopStart),
                                tint = Color.Unspecified
                            )

                            Column(
                                modifier = Modifier
                                    .padding(start = 32.dp)
                                    .align(Alignment.TopStart)
                            ) {
                                Text(
                                    text = "Tüm sözleşme hesaplarınıza ait X adet ödenmemiş fatura bulunmaktadır.",
                                    fontFamily = hind,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.W600,
                                    color = Color(0xFF444444)
                                )

                                Spacer(modifier = Modifier.height(16.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Toplam Borç:",
                                        fontFamily = hind,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.W600,
                                        color = Color(0xFF444444)
                                    )


                                    Text(
                                        text = "₺ ${totalPrice ?: "0.00"}",
                                        fontFamily = hind,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.W600,
                                        color = Color(0xFF444444)
                                    )
                                }
                            }
                        }
                    }
                }

                items(contracts) { contract ->
                    Card(
                        modifier = Modifier
                            .width(400.dp)
                            .height(370.dp)
                            .padding(start = 30.dp, end = 30.dp, top = 8.dp, bottom = 8.dp)
                            .shadow(8.dp, shape = RoundedCornerShape(10.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Text(
                                text = contract.company,
                                fontWeight = FontWeight.W600,
                                fontSize = 15.sp,
                                color = Color(0xFF444444)
                            )

                            Divider(color = Color(0xFFCCCCCC), thickness = 1.dp)

                            Column(modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = "Adres:",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.W600,
                                    color = Color(0xFF444444)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = contract.address,
                                    fontSize = 14.sp,
                                    color = Color(0xFF444444)
                                )
                            }

                            Divider(color = Color(0xFFCCCCCC), thickness = 1.dp)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Tesisat Numarası:",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.W600,
                                    color = Color(0xFF444444)
                                )
                                Text(
                                    text = maskString(contract.installationNumber),
                                    fontSize = 14.sp,
                                    color = Color(0xFF444444)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Sözleşme",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.W600,
                                        color = Color(0xFF444444)
                                    )
                                    Text(
                                        text = "Hesap Numarası:",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.W600,
                                        color = Color(0xFF444444)
                                    )
                                }
                                Text(
                                    text = maskString(contract.contractAccountNumber),
                                    fontSize = 14.sp,
                                    color = Color(0xFF444444),
                                    modifier = Modifier.align(Alignment.CenterVertically)
                                )
                            }

                            Divider(color = Color(0xFFCCCCCC), thickness = 1.dp)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "Güncel Borç:",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.W600,
                                    color = Color(0xFF444444)
                                )
                                Text(
                                    text = "₺${contract.amount}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF444444)
                                )
                            }

                            Button(
                                onClick = {

                                    if (contract.company == "Evim") {
                                        navController.navigate(Screen.Evim.route)
                                    } else if (contract.company == "İş Yerim") {
                                        navController.navigate(Screen.Isyerim.route)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(55.dp)
                                    .padding(top = 8.dp),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.Transparent
                                ),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            brush = Brush.linearGradient(
                                                colors = listOf(
                                                    Color(0xFFFCEE50),
                                                    Color(0xFFEEA540)
                                                )
                                            ),
                                            shape = RoundedCornerShape(10.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "Görüntüle",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


fun maskString(value: String, visibleLength: Int = 3): String {
    return if (value.length > visibleLength) {
        val visiblePart = value.take(visibleLength)
        val maskedPart = "X".repeat(value.length - visibleLength)
        "$visiblePart$maskedPart"
    } else {
        value
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Evim : Screen("evim")
    object Isyerim : Screen("isyeri")
    object Validation : Screen("validation")
}




@Preview(showBackground = true)
@Composable
fun PreviewFatura() {
    val navController = rememberNavController()
    EnerjisaAppTheme {
        Fatura(navController = navController)
    }
}




