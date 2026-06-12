package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun NOTES(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 800.dp)
            .background(color = Color.White)
    ) {
        Text(
            text = "Notes / Materials",
            color = Color.Black,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 24.dp,
                    y = 37.dp))
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 10.dp,
                    y = 87.dp)
                .requiredSize(size = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 130.dp,
                    y = 87.dp)
                .requiredSize(size = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 250.dp,
                    y = 87.dp)
                .requiredSize(size = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 10.dp,
                    y = 222.dp)
                .requiredSize(size = 100.dp)){ }
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 130.dp,
                    y = 222.dp)
                .requiredSize(size = 100.dp)){ }
        Text(
            text = "Cryptography & Network Security",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 5.5.dp,
                    y = 262.dp)
                .requiredWidth(width = 89.dp)
                .requiredHeight(height = 39.dp))
        Text(
            text = "Cloud Computing",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 128.5.dp,
                    y = 257.dp)
                .requiredWidth(width = 89.dp)
                .requiredHeight(height = 39.dp))
        Button(
            onClick = { },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 250.dp,
                    y = 222.dp)
                .requiredSize(size = 100.dp)){ }
        Text(
            text = "OBM752 ",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-137).dp,
                    y = 105.dp)
                .requiredWidth(width = 50.dp)
                .requiredHeight(height = 13.dp))
        Text(
            text = "IT8705",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-137).dp,
                    y = 236.dp)
                .requiredWidth(width = 50.dp)
                .requiredHeight(height = 13.dp))
        Text(
            text = "CS8792 ",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-14).dp,
                    y = 234.dp)
                .requiredWidth(width = 50.dp)
                .requiredHeight(height = 13.dp))
        Text(
            text = "CS8791 ",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 109.dp,
                    y = 232.dp)
                .requiredWidth(width = 50.dp)
                .requiredHeight(height = 13.dp))
        Text(
            text = "MG8591",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-14).dp,
                    y = 105.dp)
                .requiredWidth(width = 50.dp)
                .requiredHeight(height = 13.dp))
        Text(
            text = "IT8761 ",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 109.dp,
                    y = 105.dp)
                .requiredWidth(width = 50.dp)
                .requiredHeight(height = 13.dp))
        Text(
            text = "Deep Learning",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-116).dp,
                    y = 131.dp)
                .requiredWidth(width = 92.dp)
                .requiredHeight(height = 12.dp))
        Text(
            text = "Principles of Management",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 1.5.dp,
                    y = 130.dp)
                .requiredWidth(width = 81.dp)
                .requiredHeight(height = 27.dp))
        Text(
            text = "Software Project Management",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-110.5).dp,
                    y = 262.dp)
                .requiredWidth(width = 103.dp)
                .requiredHeight(height = 27.dp))
        Text(
            text = " Neural Network Lab",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 124.5.dp,
                    y = 126.dp)
                .requiredWidth(width = 81.dp)
                .requiredHeight(height = 27.dp))
        Property1Variant2(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 0.dp,
                    y = 726.dp))
    }
}

@Composable
fun Property1Variant2(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 74.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = Brush.linearGradient(
                    0f to Color(0xff161697),
                    1f to Color(0xff9747ff),
                    start = Offset(-5f, 32f),
                    end = Offset(309f, 37f))))
        Image(
            painter = painterResource(id = R.drawable.home),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.book),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.ellipse_6),
            contentDescription = "Ellipse 6",
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.search),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.person),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
    }
}

@Preview(widthDp = 360, heightDp = 800)
@Composable
private fun NOTESPreview() {
    NOTES(Modifier)
}