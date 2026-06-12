@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3Api::class)

package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    FirstPage(
                        modifier = Modifier.padding(innerPadding)
                    )
                    LoginPage(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun FirstPage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 800.dp)
            .background(color = Color.White)
    ) {
        Image(
            painter = painterResource(id = R.drawable.academic_ally),
            contentDescription = "images 1",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 90.dp,
                    y = 220.dp
                )
                .requiredWidth(width = 177.dp)
                .requiredHeight(height = 143.dp))
        TextButton(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.25.dp,
                    y = 449.dp
                )
                .requiredWidth(width = 113.dp)
                .requiredHeight(height = 38.dp)
        ) {
            Box(
                modifier = Modifier
                    .requiredWidth(width = 113.dp)
                    .requiredHeight(height = 38.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(shape = RoundedCornerShape(75.dp))
                        .background(color = Color(0xffd9d9d9))
                        .border(
                            border = BorderStroke(0.75.dp, Color(0xff161697)),
                            shape = RoundedCornerShape(75.dp)
                        ))
                Text(
                    text = "Log in",
                    color = Color(0xff161697),
                    style = TextStyle(
                        fontSize = 20.sp),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxSize())

            }
        }
        TextButton(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.25.dp,
                    y = 0.dp
                )
                .fillMaxHeight()
                .requiredWidth(width = 113.dp)
        ) {
            Box(
                modifier = Modifier
                    .requiredWidth(width = 113.dp)
                    .requiredHeight(height = 38.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(shape = RoundedCornerShape(75.dp))
                        .background(color = Color(0xffd9d9d9))
                        .border(
                            border = BorderStroke(0.75.dp, Color(0xff161697)),
                            shape = RoundedCornerShape(75.dp)
                        ))
                Text(
                    text = "Sign up",
                    color = Color(0xff161697),
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontSize = 20.sp),
                    modifier = Modifier
                        .fillMaxSize())

            }
        }
    }
}

@Preview(widthDp = 360, heightDp = 800)
@Composable
fun FirstPagePreview() {
    FirstPage(Modifier)
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginPage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 800.dp)
            .background(color = Color.White)
    ) {
        Text(
            text = "Welcome to UPES",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 2.5.dp,
                    y = 179.dp
                ))
        Text(
            text = "GET ACCESS TO  ALL WORK FROM HERE",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 87.dp,
                    y = 222.dp
                )
                .requiredWidth(width = 217.dp)
                .requiredHeight(height = 18.dp))
        Image(
            painter = painterResource(id = R.drawable.upes_logo_01),
            contentDescription = "images 1",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 95.dp,
                    y = 60.dp
                )
                .requiredWidth(width = 170.dp)
                .requiredHeight(height = 103.dp))

        Image(
            painter = painterResource(id = R.drawable.google_1),
            contentDescription = "google 1",
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = (-0.125).dp,
                    y = 278.dp
                )
                .requiredSize(size = 34.dp))
        TextField(
            value = "",
            onValueChange = {},
            colors = TextFieldDefaults.textFieldColors(
                containerColor = Color(0xffd9d9d9).copy(alpha = 0.5f)),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.dp,
                    y = 357.5.dp
                )
                .requiredWidth(width = 200.dp)
                .requiredHeight(height = 30.dp)
                .clip(shape = RoundedCornerShape(100.dp)))
        TextField(
            value = "",
            onValueChange = {},
            colors = TextFieldDefaults.textFieldColors(
                containerColor = Color(0xffd9d9d9).copy(alpha = 0.5f)),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.dp,
                    y = 411.dp
                )
                .requiredWidth(width = 200.dp)
                .requiredHeight(height = 30.dp)
                .clip(shape = RoundedCornerShape(100.dp)))
        Text(
            text = "Email Address",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.5.dp,
                    y = 365.dp
                ))
        Text(
            text = "Password",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.dp,
                    y = 419.dp
                ))
        Text(
            text = "Forget Password",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Light),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.5.dp,
                    y = 446.dp
                ))
        Image(
            painter = painterResource(id = R.drawable.image_1),
            contentDescription = "image 1",
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.dp,
                    y = 547.dp
                )
                .requiredWidth(width = 370.dp)
                .requiredHeight(height = 247.dp))
        TextButton(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 0.1875.dp,
                    y = 506.dp
                )
                .requiredWidth(width = 84.dp)
                .requiredHeight(height = 28.dp)
        ) {
            Box(
                modifier = Modifier
                    .requiredWidth(width = 84.dp)
                    .requiredHeight(height = 28.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(shape = RoundedCornerShape(56.25.dp))
                        .background(color = Color(0xffd9d9d9))
                        .border(
                            border = BorderStroke(0.5625.dp, Color(0xff161697)),
                            shape = RoundedCornerShape(56.25.dp)
                        ))
                Text(
                    text = "Login",
                    color = Color(0xff161697),
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontSize = 15.000000953674316.sp),
                    modifier = Modifier
                        .fillMaxSize())

            }
        }
    }
}

@Preview(widthDp = 360, heightDp = 800)
@Composable
fun LoginPagePreview() {
    LoginPage(Modifier)
}


@Composable
fun Signup(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 800.dp)
            .background(color = Color.White)
    ) {
        Image(
            painter = painterResource(id = R.drawable.image_2),
            contentDescription = "image 2",
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.0625.dp,
                    y = 577.6875.dp)
                .requiredSize(size = 208.dp))
        Image(
            painter = painterResource(id = R.drawable.upes_logo_01),
            contentDescription = "images 1",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 91.dp,
                    y = 60.dp)
                .requiredWidth(width = 185.dp)
                .requiredHeight(height = 107.dp))
        Text(
            text = "Welcome to UPES",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(
                    x = 2.5.dp,
                    y = 179.dp
                ))
        Text(
            text = "GET ACCESS TO  ALL WORK FROM HERE",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 87.dp,
                    y = 222.dp
                )
                .requiredWidth(width = 217.dp)
                .requiredHeight(height = 18.dp))
        TextButton(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.1875.dp,
                    y = 140.dp)
                .fillMaxHeight()
                .requiredWidth(width = 84.dp)
        ) {
            Box(
                modifier = Modifier
                    .requiredWidth(width = 84.dp)
                    .requiredHeight(height = 28.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(shape = RoundedCornerShape(56.25.dp))
                        .background(color = Color(0xffd9d9d9))
                        .border(border = BorderStroke(0.5625.dp, Color(0xff161697)),
                            shape = RoundedCornerShape(56.25.dp)))
                Text(
                    text = "Sign up",
                    color = Color(0xff161697),
                    textAlign = TextAlign.Center,
                    style = TextStyle(
                        fontSize = 15.000000953674316.sp),
                    modifier = Modifier
                        .fillMaxSize())

            }
        }
        OutlinedTextField(
            value = "",
            onValueChange = {},
            colors = TextFieldDefaults.textFieldColors(
                containerColor = Color(0xffd9d9d9).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.dp,
                    y = 289.dp)
                .requiredWidth(width = 200.dp)
                .requiredHeight(height = 30.dp)
                .clip(shape = RoundedCornerShape(100.dp)))
        Text(
            text = "Full Name",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 3.5.dp,
                    y = 296.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            colors = TextFieldDefaults.textFieldColors(
                containerColor = Color(0xffd9d9d9).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.dp,
                    y = 343.dp)
                .requiredWidth(width = 200.dp)
                .requiredHeight(height = 30.dp)
                .clip(shape = RoundedCornerShape(100.dp)))
        Text(
            text = "Email Address",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 3.5.dp,
                    y = 351.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            colors = TextFieldDefaults.textFieldColors(
                containerColor = Color(0xffd9d9d9).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.dp,
                    y = 397.dp)
                .requiredWidth(width = 200.dp)
                .requiredHeight(height = 30.dp)
                .clip(shape = RoundedCornerShape(100.dp)))
        Text(
            text = "Create Password",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.dp,
                    y = 405.dp))
        Text(
            text = "Re-enter Password",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.dp,
                    y = 459.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            colors = TextFieldDefaults.textFieldColors(
                containerColor = Color(0xffd9d9d9).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 4.dp,
                    y = 451.dp)
                .requiredWidth(width = 200.dp)
                .requiredHeight(height = 30.dp)
                .clip(shape = RoundedCornerShape(100.dp)))
    }
}

@Preview(widthDp = 360, heightDp = 800)
@Composable
fun SignupPreview() {
    Signup(Modifier)
}


