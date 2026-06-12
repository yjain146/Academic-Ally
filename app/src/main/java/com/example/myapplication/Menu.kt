@file:OptIn(ExperimentalMaterial3Api::class)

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TimeInput
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.time.Clock


@Composable
fun Menu(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 800.dp)
            .background(color = Color.White)
    ) {
        Button(
            onClick = { },
            shape = RoundedCornerShape(topEnd = 100.dp, bottomEnd = 100.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff161697)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 261.dp,
                    y = 102.dp
                )
                .requiredWidth(width = 56.dp)
                .requiredHeight(height = 50.dp)){ }
        Box(modifier = modifier
            .requiredWidth(width = 56.dp)
            .requiredHeight(height = 50.dp)
            .offset(
                x = 261.dp,
                y = 102.dp
            ))
        Image(
            painter = painterResource(id = R.drawable.search),
            contentDescription = "search 2",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 274.dp,
                    y = 115.dp
                )
                .requiredWidth(width = 28.dp)
                .requiredHeight(height = 25.dp))
        Text(
            text = "Search",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 64.dp,
                    y = 117.dp
                )
                .requiredWidth(width = 100.dp))
        Text(
            text = "CGPA CALCULATOR",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 49.dp,
                    y = 548.dp
                )
                .requiredWidth(width = 105.dp))
        Text(
            text = "PAYMENT DUES",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 56.dp,
                    y = 684.dp
                )
                .requiredWidth(width = 84.dp))
        Text(
            text = "FORMS",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 246.dp,
                    y = 684.dp
                )
                .requiredWidth(width = 40.dp))
        Text(
            text = "RESULTS",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 244.dp,
                    y = 548.dp
                )
                .requiredWidth(width = 50.dp))
        Text(
            text = "EVENTS",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 246.dp,
                    y = 410.dp
                )
                .requiredWidth(width = 44.dp))
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffd9d9d9)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 41.dp,
                    y = 443.dp
                )
                .requiredWidth(width = 113.dp)
                .requiredHeight(height = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffd9d9d9)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 213.dp,
                    y = 443.dp
                )
                .requiredWidth(width = 112.dp)
                .requiredHeight(height = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffd9d9d9)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 213.dp,
                    y = 581.dp
                )
                .requiredWidth(width = 112.dp)
                .requiredHeight(height = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffd9d9d9)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 41.dp,
                    y = 581.dp
                )
                .requiredWidth(width = 113.dp)
                .requiredHeight(height = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffd9d9d9)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 213.dp,
                    y = 305.dp
                )
                .requiredWidth(width = 112.dp)
                .requiredHeight(height = 100.dp)){ }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 252.dp,
                    y = 343.dp
                )
                .requiredWidth(width = 34.dp)
                .requiredHeight(height = 30.dp)
        ) {
//            Image(
//                painter = painterResource(id = R.drawable.rectangle),
//                contentDescription = "Rectangle",
//                modifier = Modifier
//                    .requiredSize(size = 30.dp))
        }
//        Image(
//            painter = painterResource(id = R.drawable.rectangle),
//            contentDescription = "Rectangle",
//            modifier = Modifier
//                .align(alignment = Alignment.TopStart)
//                .offset(x = 82.dp,
//                    y = 478.dp)
//                .requiredWidth(width = 34.dp)
//                .requiredHeight(height = 30.dp))
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 252.dp,
                    y = 478.dp
                )
                .requiredWidth(width = 34.dp)
                .requiredHeight(height = 30.dp)
        ) {
//            Image(
//                painter = painterResource(id = R.drawable.rectangle),
//                contentDescription = "Rectangle",
//                modifier = Modifier
//                    .requiredSize(size = 30.dp))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 252.dp,
                    y = 613.dp
                )
                .requiredWidth(width = 34.dp)
                .requiredHeight(height = 30.dp)
        ) {
//            Image(
//                painter = painterResource(id = R.drawable.rectangle),
//                contentDescription = "Rectangle",
//                modifier = Modifier
//                    .requiredSize(size = 30.dp))
        }
        Text(
            text = "NOTES",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 77.dp,
                    y = 410.dp
                )
                .requiredWidth(width = 39.dp))
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xffd9d9d9)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 42.dp,
                    y = 305.dp
                )
                .requiredWidth(width = 112.dp)
                .requiredHeight(height = 100.dp)){ }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 27.dp,
                    y = 343.dp
                )
                .requiredWidth(width = 34.dp)
                .requiredHeight(height = 30.dp)
        ) {
//            Image(
//                painter = painterResource(id = R.drawable.rectangle),
//                contentDescription = "Rectangle",
//                modifier = Modifier
//                    .align(alignment = Alignment.TopStart)
//                    .offset(x = 54.dp,
//                        y = 0.dp)
//                    .requiredSize(size = 30.dp))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 77.dp,
                    y = 616.dp
                )
                .requiredWidth(width = 34.dp)
                .requiredHeight(height = 30.dp)
        ) {
//            Image(
//                painter = painterResource(id = R.drawable.rectangle),
//                contentDescription = "Rectangle",
//                modifier = Modifier
//                    .requiredSize(size = 30.dp))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 56.9736328125.dp,
                    y = 220.dp
                )
                .requiredWidth(width = 70.dp)
                .requiredHeight(height = 30.dp)
        ) {
            OutlinedButton(
                onClick = { },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color.Black),
                modifier = Modifier
                    .requiredWidth(width = 70.dp)
                    .requiredHeight(height = 30.dp)){ }
            Text(
                text = "events",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium),
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(
                        x = 17.503662109375.dp,
                        y = 9.dp
                    )
                    .requiredWidth(width = 38.dp))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 140.11669921875.dp,
                    y = 220.dp
                )
                .requiredWidth(width = 70.dp)
                .requiredHeight(height = 30.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                colors = TextFieldDefaults.textFieldColors(
                    containerColor = Color.White),
                modifier = Modifier
                    .requiredWidth(width = 70.dp)
                    .requiredHeight(height = 30.dp))
            Text(
                text = "Sports",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium),
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(
                        x = 16.40966796875.dp,
                        y = 9.dp
                    )
                    .requiredWidth(width = 37.dp))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 223.25927734375.dp,
                    y = 220.dp
                )
                .requiredWidth(width = 80.dp)
                .requiredHeight(height = 30.dp)
        ) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                colors = TextFieldDefaults.textFieldColors(
                    containerColor = Color.White),
                modifier = Modifier
                    .requiredWidth(width = 80.dp)
                    .requiredHeight(height = 30.dp))
        }
        Text(
            text = "Admissions",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 231.dp,
                    y = 229.dp
                )
                .requiredWidth(width = 65.dp))
        Text(
            text = "Most Searches",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(
                    x = 56.dp,
                    y = 187.dp
                )
                .requiredWidth(width = 84.dp))
    }
}

@Preview(widthDp = 360, heightDp = 800)
@Composable
private fun MenuPreview() {
    Menu(Modifier)
}