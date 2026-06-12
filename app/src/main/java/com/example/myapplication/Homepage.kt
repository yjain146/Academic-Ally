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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
fun HomePage(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 1244.dp)
            .background(color = Color.White)
    ) {
        Text(
            text = "Today’s Class",
            color = Color.Black,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 22.dp,
                    y = 129.dp))
        Text(
            text = "Submission Task",
            color = Color.Black,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 22.dp,
                    y = 284.dp))
        Text(
            text = "Attendance",
            color = Color.Black,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 23.dp,
                    y = 622.dp))
        Text(
            text = "Upcoming Schedules",
            color = Color.Black,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 23.dp,
                    y = 984.dp))
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 19.dp,
                    y = 168.dp)
                .requiredWidth(width = 341.dp)
                .requiredHeight(height = 80.dp)
        ) {
            Box(
                modifier = Modifier
                    .requiredWidth(width = 1180.dp)
                    .requiredHeight(height = 80.dp)
            ) {
                Box(
                    modifier = Modifier
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xffa5f1e9).copy(alpha = 0.5f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "8:00 - 9:00 AM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Cryptography & Network System",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 170.dp,
                            y = 0.dp)
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xffa5f1e9).copy(alpha = 0.3f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "9:00 - 10:00 AM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Cloud Computing",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 340.dp,
                            y = 0.dp)
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xff93c6e7).copy(alpha = 0.38f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "9:55 - 10:45 AM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Software Project Management",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 510.dp,
                            y = 0.dp)
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xffb9e9fc).copy(alpha = 0.3f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "10:45 - 11:35 AM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Hospital Management",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 680.dp,
                            y = 0.dp)
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xffb9e9fc).copy(alpha = 0.3f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "11:35 - 12:25 PM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Principles of Management",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 850.dp,
                            y = 0.dp)
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "1:10 - 2:00 PM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Cloud Computing Lab",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 1020.dp,
                            y = 0.dp)
                        .requiredWidth(width = 160.dp)
                        .requiredHeight(height = 80.dp)
                ) {
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
                        modifier = Modifier
                            .requiredWidth(width = 160.dp)
                            .requiredHeight(height = 80.dp)){ }
                    Text(
                        text = "2:00 - 2:50 PM",
                        color = Color(0xff161697),
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .fillMaxSize())
                    Text(
                        text = "Software Project Management",
                        color = Color.Black,
                        style = TextStyle(
                            fontSize = 10.sp),
                        modifier = Modifier
                            .align(alignment = Alignment.TopCenter)
                            .offset(x = 3.dp,
                                y = 17.dp)
                            .requiredWidth(width = 144.dp))
                }
            }
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 15.dp,
                    y = 420.dp)
                .requiredWidth(width = 330.dp)
                .requiredHeight(height = 80.dp)
        ) {
            Button(
                onClick = { },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xff9747ff).copy(alpha = 0.51f)),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 0.dp)
                    .requiredWidth(width = 330.dp)
                    .requiredHeight(height = 80.dp)){ }
            Text(
                text = "Cloud Computing",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-23).dp,
                        y = 40.dp)
                    .requiredWidth(width = 200.dp))
            Text(
                text = "09/05/2024",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 5.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 139.dp,
                        y = 67.dp)
                    .requiredWidth(width = 32.dp))
            Text(
                text = "Aws Server Installation",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-23).dp,
                        y = 14.dp)
                    .requiredWidth(width = 200.dp))
//            Clock(
//                modifier = Modifier
//                    .align(alignment = Alignment.TopStart)
//                    .offset(x = 277.dp,
//                        y = 66.dp))

            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 15.dp,
                        y = 34.dp)
                    .requiredSize(size = 13.dp)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xff9747ff)))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 15.dp,
                    y = 1020.dp)
                .requiredWidth(width = 330.dp)
                .requiredHeight(height = 80.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 0.dp)
                    .requiredWidth(width = 330.dp)
                    .requiredHeight(height = 80.dp)
                    .clip(shape = RoundedCornerShape(10.dp))
                    .background(color = Color(0xff9747ff).copy(alpha = 0.51f)))
            Text(
                text = "For all Students",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-23).dp,
                        y = 40.dp)
                    .requiredWidth(width = 200.dp))
            Text(
                text = "16/09/2024",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 5.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 139.dp,
                        y = 67.dp)
                    .requiredWidth(width = 32.dp))
            Text(
                text = "Spandan",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-23).dp,
                        y = 14.dp)
                    .requiredWidth(width = 200.dp))
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 15.dp,
                        y = 34.dp)
                    .requiredSize(size = 13.dp)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xff9747ff)))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 15.dp,
                    y = 514.dp)
                .requiredWidth(width = 330.dp)
                .requiredHeight(height = 80.dp)
        ) {
            Button(
                onClick = { },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xffa5f1e9).copy(alpha = 0.5f)),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 0.dp)
                    .requiredWidth(width = 330.dp)
                    .requiredHeight(height = 80.dp)){ }
            Text(
                text = "Software Project Management",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-23).dp,
                        y = 40.dp)
                    .requiredWidth(width = 200.dp))
            Text(
                text = "09/05/2024",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 5.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 139.dp,
                        y = 67.dp)
                    .requiredWidth(width = 32.dp))
            Text(
                text = "Case Study",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-73).dp,
                        y = 14.dp)
                    .requiredWidth(width = 100.dp))
//            Clock(
//                modifier = Modifier
//                    .align(alignment = Alignment.TopStart)
//                    .offset(x = 277.dp,
//                        y = 66.dp))
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 15.dp,
                        y = 34.dp)
                    .requiredSize(size = 13.dp)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xff79e0ee)))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 17.dp,
                    y = 1117.dp)
                .requiredWidth(width = 330.dp)
                .requiredHeight(height = 80.dp)
        ) {
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 0.dp)
                    .requiredWidth(width = 330.dp)
                    .requiredHeight(height = 80.dp)
                    .clip(shape = RoundedCornerShape(10.dp))
                    .background(color = Color(0xffa5f1e9).copy(alpha = 0.5f)))
            Text(
                text = "Prize distribution for winning and participating students",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 4.5.dp,
                        y = 40.dp)
                    .requiredWidth(width = 255.dp))
            Text(
                text = "09/10/2024",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 5.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 139.dp,
                        y = 67.dp)
                    .requiredWidth(width = 32.dp))
            Text(
                text = "Hackathon",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-73).dp,
                        y = 14.dp)
                    .requiredWidth(width = 100.dp))
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 15.dp,
                        y = 34.dp)
                    .requiredSize(size = 13.dp)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xff79e0ee)))
        }
//        Button(
//            onClick = { },
//            colors = ButtonDefaults.buttonColors(containerColor = Color(0xff161697)),
//            modifier = Modifier
//                .fillMaxSize()){ }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 15.dp,
                    y = 326.dp)
                .requiredWidth(width = 330.dp)
                .requiredHeight(height = 73.dp)
        ) {
            Button(
                onClick = { },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xff79e0ee).copy(alpha = 0.3f)),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 0.dp)
                    .requiredWidth(width = 330.dp)
                    .requiredHeight(height = 73.dp)){ }
            Text(
                text = "Cryptography & Network Security",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-23).dp,
                        y = 36.719482421875.dp)
                    .requiredWidth(width = 200.dp)
                    .requiredHeight(height = 12.dp))
            Text(
                text = "09/05/2024",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 5.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 139.dp,
                        y = 61.505126953125.dp)
                    .requiredWidth(width = 32.dp)
                    .requiredHeight(height = 6.dp))
            Text(
                text = "Assignment 3",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = (-73).dp,
                        y = 12.851806640625.dp)
                    .requiredWidth(width = 100.dp)
                    .requiredHeight(height = 12.dp))
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 277.dp,
                        y = 60.5870361328125.dp)
                    .requiredWidth(width = 8.dp)
                    .requiredHeight(height = 7.dp)
            ) {
//                Image(
//                    painter = painterResource(id = R.drawable.rectangle),
//                    contentDescription = "Rectangle",
//                    modifier = Modifier
//                        .requiredSize(size = 8.dp))
            }
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 15.dp,
                        y = 31.2115478515625.dp)
                    .requiredWidth(width = 13.dp)
                    .requiredHeight(height = 11.dp)
                    .clip(CircleShape)
                    .background(color = Color(0xff79e0ee)))
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 0.dp,
                    y = 658.dp)
                .requiredWidth(width = 330.dp)
                .requiredHeight(height = 298.dp)
                .clip(shape = RoundedCornerShape(10.dp))
                .background(color = Color(0xff79e0ee).copy(alpha = 0.3f)))
        Text(
            text = "Subjects",
            color = Color(0xff9747ff),
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-93).dp,
                    y = 669.dp)
                .requiredWidth(width = 100.dp))
        Text(
            text = "Jan-May 2024",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 107.dp,
                    y = 676.260009765625.dp)
                .requiredWidth(width = 82.dp)
                .requiredHeight(height = 12.dp))
//        Image(
//            painter = painterResource(id = R.drawable.rectangle),
//            contentDescription = "Rectangle",
//            modifier = Modifier
//                .align(alignment = Alignment.TopStart)
//                .offset(x = 225.dp,
//                    y = 675.25.dp)
//                .requiredWidth(width = 15.dp)
//                .requiredHeight(height = 15.dp))
//        Image(
//            painter = painterResource(id = R.drawable.rectangle),
//            contentDescription = "Rectangle",
//            modifier = Modifier
//                .align(alignment = Alignment.TopStart)
//                .offset(x = 286.dp,
//                    y = 1084.dp)
//                .requiredWidth(width = 11.dp)
//                .requiredHeight(height = 11.dp))
//        Image(
//            painter = painterResource(id = R.drawable.rectangle),
//            contentDescription = "Rectangle",
//            modifier = Modifier
//                .align(alignment = Alignment.TopStart)
//                .offset(x = 286.dp,
//                    y = 1181.dp)
//                .requiredWidth(width = 11.dp)
//                .requiredHeight(height = 11.dp))
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 36.dp,
                    y = 705.dp)
                .requiredWidth(width = 137.dp)
                .requiredHeight(height = 223.dp)
        ) {
            Text(
                text = "OBM752 - ( 32/45 ) 71%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 0.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "MG8591 - ( 26/31 ) 84%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 26.25994873046875.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "IT8761 - ( 10/14 ) 71%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 52.51995849609375.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "IT8711 - ( 11/11 ) 100%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 78.77996826171875.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "IT8075 - ( 32/45 ) 71%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 105.03997802734375.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "IBM - ( 32/45 ) 71%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 131.29998779296875.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "DMI001 - ( 32/45 ) 71%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 157.5599365234375.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "CS8792 - ( 32/45 ) 71%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 183.8199462890625.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
            Text(
                text = "CS8791 - ( 34/36 ) 94%",
                color = Color.Black,
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .align(alignment = Alignment.TopCenter)
                    .offset(x = 0.dp,
                        y = 210.0799560546875.dp)
                    .requiredWidth(width = 137.dp)
                    .requiredHeight(height = 13.dp))
        }
        Property1Default(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 180.dp,
                    y = 750.dp))
        Property1Default(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 0.dp,
                    y = 1170.dp))
        Box(
            modifier = Modifier
                .requiredWidth(width = 360.dp)
                .requiredHeight(height = 79.dp)
                .background(color = Color.White))
        Text(
            text = "Home Page",
            color = Color.Black,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = (-71).dp,
                    y = 37.dp)
                .requiredWidth(width = 188.dp)
                .requiredHeight(height = 84.dp))
    }
}

@Composable
fun Clock(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 8.dp)
            .requiredHeight(height = 7.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.clock),
            contentDescription = "Rectangle",
            modifier = Modifier
                .requiredSize(size = 8.dp))
    }
}

@Composable
fun Property1Default(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredSize(size = 152.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape = CircleShape)
                .background(color = Color(0xff9747ff).copy(alpha = 0.91f)))
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape = CircleShape)
                .rotate(degrees = -0.96f)
                .background(color = Color(0xff79e0ee)))
    }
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
            painter = painterResource(id = R.drawable.search),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.ellipse_6),
            contentDescription = "Ellipse 6",
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.person),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
    }
}

@Preview(widthDp = 360, heightDp = 1244)
@Composable
private fun HomePagePreview() {
    HomePage(Modifier)
}