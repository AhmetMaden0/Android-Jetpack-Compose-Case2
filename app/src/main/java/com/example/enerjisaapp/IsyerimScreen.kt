package com.example.enerjisaapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.enerjisaapp.ui.theme.hind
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IsyerimScreen(
    navController: NavController,
    viewModel: InvoiceViewModel = viewModel()) {
    val contracts by viewModel.contracts.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val invoices by viewModel.filteredInvoices2.collectAsState()
    val totalPriceCount2 by viewModel.totalPriceCount2.collectAsState()

    var showDueDateDialogIsyeri by remember { mutableStateOf(false) }
    var showDocumentNumberDialogIsyeri by remember { mutableStateOf(false) }
    var selectedInvoiceIsyeri by remember { mutableStateOf<Invoice?>(null) }



    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "FATURA DETAYI",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            fontFamily = hind,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.W600,
                            lineHeight = 22.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                        modifier = Modifier
                            .padding(start = 8.dp, top=17.dp)
                            .size(35.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.back3),
                            contentDescription = "Geri",
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                },
                actions = {
                    Spacer(modifier = Modifier.size(40.dp))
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
        Box(modifier = Modifier.padding(paddingValues)) {
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color(0xFFEEA540))
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    items(contracts) { contract ->
                        if (contract.company == "İş Yerim") {
                            Text(
                                text = "TESİSAT DETAYI",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 16.dp, start = 30.dp, end = 30.dp),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.W600,
                                color = Color(0xFF444444),
                                textAlign = TextAlign.Start
                            )

                            Card(
                                modifier = Modifier
                                    .width(400.dp)
                                    .height(480.dp)
                                    .padding(start = 30.dp, end = 30.dp, top =25.dp, bottom = 8.dp)
                                    .shadow(8.dp, shape = RoundedCornerShape(10.dp)),
                                colors = CardDefaults.cardColors(containerColor = Color.White)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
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

                                    Spacer(modifier = Modifier.height(4.dp))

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

                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(0.95f)
                                            .shadow(5.dp, shape = RoundedCornerShape(8.dp))
                                            .background(color = Color(0xFFFFFFFF), shape = RoundedCornerShape(8.dp))
                                            .padding(12.dp)
                                            .align(Alignment.CenterHorizontally)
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
                                                text = "Seçili sözleşme hesabınıza ait $totalPriceCount2 adet ödenmemiş fatura bulunmaktadır.",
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
                                                    text = "₺${contract.amount}",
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
                            Card(
                                modifier = Modifier
                                    .width(400.dp)
                                    .wrapContentHeight()
                                    .padding(start = 30.dp, end = 30.dp, top = 25.dp, bottom = 8.dp)
                                    .shadow(8.dp, shape = RoundedCornerShape(10.dp)),
                                colors = CardDefaults.cardColors(containerColor = Color.White)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(16.dp)
                                ) {

                                    // --- Başlık satırı ---
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(bottom = 4.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "Vade\nTarihi",
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF444444)
                                            )
                                        }

                                        Column(modifier = Modifier.weight(1.0f)) {
                                            Text(
                                                text = "Ödenecek\nTutar",
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF444444)
                                            )
                                        }
                                        Divider(
                                            color = Color.Transparent,
                                            modifier = Modifier
                                                .height(1.dp)
                                                .width(1.dp)
                                        )
                                        Column(modifier = Modifier.weight(0.5f)) {
                                            Spacer(modifier = Modifier.height(14.dp)) // hizalama için boşluk
                                        }

                                        Column(modifier = Modifier.weight(0.8f)) {
                                            Spacer(modifier = Modifier.height(14.dp)) // hizalama için boşluk
                                        }
                                    }

                                    // --- Fatura verileri ---
                                    invoices.take(5).forEachIndexed { index, invoice ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 4.dp)
                                        ) {
                                            // 1. Sütun - Tarih
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .padding(end = 8.dp)
                                            ) {
                                                Text(
                                                    text = invoice.dueDate,
                                                    fontSize = 14.sp,
                                                    color = Color(0xFF444444),
                                                )
                                            }

                                            Divider(
                                                color = Color(0xFFCCCCCC),
                                                modifier = Modifier
                                                    .height(20.dp)
                                                    .width(1.dp)
                                                    .padding(horizontal = 8.dp)
                                            )

                                            // 2. Sütun - Tutar
                                            Column(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .padding(end = 8.dp)
                                            ) {
                                                Text(
                                                    text = "₺${invoice.amount}",
                                                    fontSize = 14.sp,
                                                    color = Color(0xFF444444),
                                                )
                                            }

                                            Divider(
                                                color = Color(0xFFCCCCCC),
                                                modifier = Modifier
                                                    .height(20.dp)
                                                    .width(1.dp)
                                                    .padding(horizontal = 8.dp)
                                            )

                                            // 3. Sütun - Icon
                                            Column(
                                                modifier = Modifier
                                                    .weight(0.5f)
                                                    .padding(end = 8.dp)
                                            ) {
                                                Icon(
                                                    painter = painterResource(id = R.drawable.invoice),
                                                    contentDescription = "Fatura İkonu",
                                                    modifier = Modifier
                                                        .size(24.dp)
                                                        .align(Alignment.CenterHorizontally)
                                                        .clickable {
                                                            selectedInvoiceIsyeri = invoice
                                                            showDocumentNumberDialogIsyeri = true
                                                        },
                                                    tint = Color.Unspecified
                                                )
                                            }

                                            Divider(
                                                color = Color(0xFFCCCCCC),
                                                modifier = Modifier
                                                    .height(20.dp)
                                                    .width(1.dp)
                                                    .padding(horizontal = 8.dp)
                                            )

                                            // 4. Sütun - Öde
                                            Column(
                                                modifier = Modifier
                                                    .weight(0.8f)
                                                    .padding(end = 8.dp)
                                                    .align(Alignment.CenterVertically)
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    modifier = Modifier
                                                        .clickable {
                                                            selectedInvoiceIsyeri = invoice
                                                            showDueDateDialogIsyeri = true }
                                                        .align(Alignment.CenterHorizontally)
                                                ) {
                                                    Text(
                                                        text = "Öde",
                                                        fontSize = 16.sp,
                                                        color = Color(0xFFF3BC45),
                                                    )
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Icon(
                                                        painter = painterResource(id = R.drawable.top),
                                                        contentDescription = "Top İkonu",
                                                        tint = Color(0xFFF3BC45),
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            }
                                        }

                                        Divider(
                                            color = Color(0xFFCCCCCC),
                                            modifier = Modifier
                                                .padding(vertical = 4.dp)
                                                .height(1.dp)
                                        )
                                    }
                                }
                            }

                            //Validation Butonu
                            Button(
                                onClick = { navController.navigate(Screen.Validation.route) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 30.dp)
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
                                        text = "Validation",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }

                // Vade Tarihi Popup
                if (showDueDateDialogIsyeri && selectedInvoiceIsyeri != null) {
                    AlertDialog(
                        onDismissRequest = { showDueDateDialogIsyeri = false },
                        confirmButton = {
                            Button(
                                onClick = { showDueDateDialogIsyeri = false },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 24.dp)
                                    .height(48.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF3BC45)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(text = "Tamam", color = Color.White)
                            }
                        },
                        title = {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.warning),
                                    contentDescription = "Uyarı",
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(56.dp)
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Text(
                                    text = "Son Ödeme Tarihi",
                                    style = TextStyle(fontSize = 18.sp, fontWeight = FontWeight.Bold),
                                    color = Color.Black
                                )
                            }

                        },
                        text = {
                            Text(
                                "Bu fatura ${selectedInvoiceIsyeri!!.dueDate} tarihine kadar ödenmesi gerekmektedir.",
                                textAlign = TextAlign.Center
                            )
                        },
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                // Döküman Numarası Popup
                if (showDocumentNumberDialogIsyeri && selectedInvoiceIsyeri != null) {
                    AlertDialog(
                        onDismissRequest = { showDocumentNumberDialogIsyeri = false },
                        confirmButton = {
                            Button(
                                onClick = { showDocumentNumberDialogIsyeri = false },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 24.dp)
                                    .height(48.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF3BC45)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(text = "Tamam", color = Color.White)
                            }
                        },
                        title = {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.warning),
                                    contentDescription = "Uyarı",
                                    tint = Color.Unspecified,
                                    modifier = Modifier.size(56.dp) // biraz daha büyük
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Döküman Numarası",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color.Black
                                )
                            }
                        },
                        text = {
                            Text(
                                text = "Bu faturaya ait döküman numarası ${selectedInvoiceIsyeri!!.documentNumber}’dir. Bu numaraya istinaden işlemlerinizi gerçekleştirebilirsiniz.",
                                textAlign = TextAlign.Center,
                                fontSize = 16.sp
                            )
                        },
                        shape = RoundedCornerShape(12.dp)
                    )
                }

            }
        }
    }
}
