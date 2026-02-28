package com.example.enerjisaapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.runtime.remember
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.draw.clip



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Validation(){
    var name by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf(false) }

    var tc by remember { mutableStateOf("") }
    var tcError by remember { mutableStateOf(false) }

    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }

    var phone by remember { mutableStateOf("") }
    var phoneError by remember { mutableStateOf(false) }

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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            item {
                Text(
                    text = "KİŞİSEL BİLGİLER",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp, start = 30.dp, end = 30.dp),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W600,
                    color = Color(0xFF444444),
                    textAlign = TextAlign.Start
                )

                Card(
                    modifier = Modifier
                        .width(400.dp)
                        .wrapContentHeight()
                        .padding(start = 30.dp, end = 30.dp, top = 25.dp, bottom = 8.dp)
                        .shadow(8.dp, shape = RoundedCornerShape(10.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Box(modifier = Modifier.padding(16.dp)) {
                        Column {
                            // Ad Soyad
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Column {
                                    Text(
                                        text = "Adınız ve Soyadınız",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF444444),
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )

                                    OutlinedTextField(
                                        value = name,
                                        onValueChange = {
                                            name = it
                                            nameError = it.trim().split(" ").size < 2
                                        },
                                        isError = nameError,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 4.dp)
                                            .height(55.dp),
                                        placeholder = {
                                            Text(
                                                "Ad Soyad",
                                                textAlign = TextAlign.Start,
                                                fontSize = 14.sp,
                                                fontStyle = FontStyle.Italic,
                                                color = Color(0xFFAAAAAA)
                                            )
                                        },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedContainerColor = Color(0xFFF3F3F3),
                                            unfocusedContainerColor = Color(0xFFF3F3F3),
                                            errorContainerColor = Color(0xFFF3F3F3),
                                            focusedBorderColor = Color.Transparent,
                                            unfocusedBorderColor = Color.Transparent,
                                        )
                                    )
                                    if (nameError) {
                                        Text(
                                            text = "Lütfen ad ve soyad giriniz !",
                                            color = Color.Red,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // TC Kimlik
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Column {
                                    Text(
                                        text = "T.C. Kimlik Numaranız",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF444444),
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )

                                    OutlinedTextField(
                                        value = tc,
                                        onValueChange = {
                                            tc = it
                                            tcError = !isValidTC(it)
                                        },
                                        isError = tcError,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 4.dp)
                                            .height(55.dp),
                                        placeholder = {
                                            Text(
                                                "TC Kimlik Numarası",
                                                textAlign = TextAlign.Start,
                                                fontSize = 14.sp,
                                                fontStyle = FontStyle.Italic,
                                                color = Color(0xFFAAAAAA)
                                            )
                                        },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedContainerColor = Color(0xFFF3F3F3),
                                            unfocusedContainerColor = Color(0xFFF3F3F3),
                                            errorContainerColor = Color(0xFFF3F3F3),
                                            focusedBorderColor = Color.Transparent,
                                            unfocusedBorderColor = Color.Transparent,
                                        ),
                                        keyboardOptions = KeyboardOptions.Default.copy(
                                            imeAction = ImeAction.Done
                                        )
                                    )
                                    if (tcError) {
                                        Text(
                                            text = "Lütfen geçerli bir TC giriniz !",
                                            color = Color.Red,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // E-mail
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Column {
                                    Text(
                                        text = "E-posta Adresiniz",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF444444),
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )

                                    OutlinedTextField(
                                        value = email,
                                        onValueChange = {
                                            email = it
                                            emailError = !isValidEmail(it)
                                        },
                                        isError = emailError,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 4.dp)
                                            .height(55.dp),
                                        placeholder = {
                                            Text(
                                                "E-mail",
                                                textAlign = TextAlign.Start,
                                                fontSize = 14.sp,
                                                fontStyle = FontStyle.Italic,
                                                color = Color(0xFFAAAAAA)
                                            )
                                        },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedContainerColor = Color(0xFFF3F3F3),
                                            unfocusedContainerColor = Color(0xFFF3F3F3),
                                            errorContainerColor = Color(0xFFF3F3F3),
                                            focusedBorderColor = Color.Transparent,
                                            unfocusedBorderColor = Color.Transparent,
                                        ),
                                        keyboardOptions = KeyboardOptions.Default.copy(
                                            imeAction = ImeAction.Done
                                        )
                                    )
                                    if (emailError) {
                                        Text(
                                            text = "Lütfen geçerli bir e-mail adresi giriniz!",
                                            color = Color.Red,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Cep Telefonu
                            Box(modifier = Modifier.fillMaxWidth()) {
                                Column {
                                    Text(
                                        text = "Cep Telefonu Numaranız",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF444444),
                                        modifier = Modifier.padding(bottom = 8.dp)
                                    )

                                    OutlinedTextField(
                                        value = phone,
                                        onValueChange = {
                                            phone = it
                                            phoneError = !isValidPhone(it)
                                        },
                                        isError = phoneError,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 4.dp)
                                            .height(55.dp),
                                        placeholder = {
                                            Text(
                                                "Telefon Numarası",
                                                textAlign = TextAlign.Start,
                                                fontSize = 14.sp,
                                                fontStyle = FontStyle.Italic,
                                                color = Color(0xFFAAAAAA)
                                            )
                                        },
                                        singleLine = true,
                                        shape = RoundedCornerShape(8.dp),
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedContainerColor = Color(0xFFF3F3F3),
                                            unfocusedContainerColor = Color(0xFFF3F3F3),
                                            errorContainerColor = Color(0xFFF3F3F3),
                                            focusedBorderColor = Color.Transparent,
                                            unfocusedBorderColor = Color.Transparent,
                                        ),
                                        keyboardOptions = KeyboardOptions.Default.copy(
                                            imeAction = ImeAction.Done
                                        )
                                    )
                                    if (phoneError) {
                                        Text(
                                            text = "Lütfen geçerli bir telefon numarası giriniz!",
                                            color = Color.Red,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(top = 4.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = { },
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
                                        text = "Kaydet",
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

fun isValidTC(tc: String): Boolean {
    if (tc.length != 11 || !tc.all { it.isDigit() }) return false

    val digits = tc.map { it.toString().toInt() }
    val sumOdd = digits.take(9).filterIndexed { index, _ -> index % 2 == 0 }.sum()
    val sumEven = digits.take(9).filterIndexed { index, _ -> index % 2 != 0 }.sum()

    val tenthDigit = (sumOdd * 7 - sumEven) % 10
    if (digits[9] != tenthDigit) return false

    val totalSum = digits.take(10).sum()
    val checkDigit = totalSum % 10
    return digits[10] == checkDigit
}

// Email doğrulama fonksiyonu
fun isValidEmail(email: String): Boolean {
    return email.contains("@") && email.contains(".com")
}

// Telefon doğrulama ve formatlama fonksiyonu
fun isValidPhone(phone: String): Boolean {
    val cleanPhone = phone.replace(Regex("[^0-9]"), "") // Sadece rakamları alıyoruz
    return cleanPhone.length == 10 && cleanPhone.all { it.isDigit() }
}

fun formatPhoneNumber(phone: String): String {
    return if (phone.length >= 10) {
        val areaCode = phone.substring(0, 3)
        val middle = phone.substring(3, 6)
        val last = phone.substring(6)
        "($areaCode) $middle $last"
    } else phone
}
