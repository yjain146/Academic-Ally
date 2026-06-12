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
import androidx.compose.material3.Icon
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
fun ProfilePage1(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 360.dp)
            .requiredHeight(height = 1182.dp)
            .background(color = Color.White)
    ) {
        Text(
            text = "My Profile",
            color = Color.Black,
            style = TextStyle(
                fontSize = 20.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 27.dp,
                    y = 48.dp))
        Text(
            text = "ABC",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.060062408447266.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "210520201234",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.060062408447266.sp,
                fontWeight = FontWeight.Light),
            modifier = Modifier
                .fillMaxSize())
        Image(
            painter = painterResource(id = R.drawable.ellipse_2),
            contentDescription = "Ellipse 2",
            modifier = Modifier
                .fillMaxSize()
                .clip(shape = CircleShape)
                .border(border = BorderStroke(0.75.dp, Color.Black),
                    shape = CircleShape))
        Icon(
            painter = painterResource(id = R.drawable.bell),
            contentDescription = "Bell",
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 315.dp,
                    y = 86.dp))
        Text(
            text = "About",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 26.dp,
                    y = 431.dp))
        Text(
            text = "Contact Details",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 26.dp,
                    y = 545.dp))
        Text(
            text = "Current / Ongoing Courses",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 26.dp,
                    y = 682.dp))
        Text(
            text = "1st Jan 2002",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "MALE",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "123456790",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "abc123@gmail.com",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "12, abc street, defgh, ijklm - 123456.",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Computer Science and Technology",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Date of Birth",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Contact no",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Department of Engineering",
            color = Color.Black.copy(alpha = 0.51f),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Sep 2021 - June 2025",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "2025 Passout Batch | 210520201234",
            color = Color.Black.copy(alpha = 0.51f),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Edit",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Edit",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Email",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Address",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "Gender",
            color = Color.Black,
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 29.dp,
                    y = 719.dp)
                .requiredWidth(width = 100.dp)
                .requiredHeight(height = 40.dp)
        ) {
            Text(
                text = "B.Tech CSE",
                color = Color(0xff161697),
                style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium),
                modifier = Modifier
                    .fillMaxSize())
            Box(
                modifier = Modifier
                    .requiredWidth(width = 100.dp)
                    .requiredHeight(height = 40.dp)
                    .clip(shape = RoundedCornerShape(100.dp))
                    .background(color = Color(0xff161697).copy(alpha = 0.3f)))
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 4.dp,
                        y = 5.dp)
                    .requiredSize(size = 30.dp)
                    .clip(shape = CircleShape)
                    .background(color = Color(0xff161697)))
//            Icon(
//                painter = painterResource(id = R.drawable.mortarboard),
//                contentDescription = "Mortarboard",
//                modifier = Modifier
//                    .align(alignment = Alignment.TopStart)
//                    .offset(x = 8.dp,
//                        y = 11.dp)
//                    .requiredSize(size = 20.dp))
        }
        Calendar(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 30.dp,
                    y = 815.dp))
        Text(
            text = "Projects",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 26.dp,
                    y = 871.dp))
        Text(
            text = "You have not added any yet! ",
            color = Color.Black.copy(alpha = 0.51f),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 261.dp,
                    y = 876.dp)
                .requiredWidth(width = 63.dp)
                .requiredHeight(height = 14.dp)
        ) {
            Text(
                text = "Add new",
                color = Color(0xff161697),
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .fillMaxSize())
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 0.dp,
                        y = 1.dp)
                    .requiredSize(size = 13.dp)
            ) {
                Box(
                    modifier = Modifier
                        .requiredSize(size = 13.dp)
                        .clip(shape = CircleShape)
                        .background(color = Color(0xff161697)))
                Plus(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 2.25.dp,
                            y = 2.25.dp))
            }
        }
        Text(
            text = "Certifications",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 25.dp,
                    y = 945.dp))
        Text(
            text = "You have not added any yet! ",
            color = Color.Black.copy(alpha = 0.51f),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 261.dp,
                    y = 950.dp)
                .requiredWidth(width = 63.dp)
                .requiredHeight(height = 14.dp)
        ) {
            Text(
                text = "Add new",
                color = Color(0xff161697),
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .fillMaxSize())
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 0.dp,
                        y = 1.dp)
                    .requiredSize(size = 13.dp)
            ) {
                Box(
                    modifier = Modifier
                        .requiredSize(size = 13.dp)
                        .clip(shape = CircleShape)
                        .background(color = Color(0xff161697)))
                Plus(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 2.25.dp,
                            y = 2.25.dp))
            }
        }
        Text(
            text = "Research Papers",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 25.dp,
                    y = 1014.dp))
        Text(
            text = "You have not added any yet! ",
            color = Color.Black.copy(alpha = 0.51f),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 261.dp,
                    y = 1015.dp)
                .requiredWidth(width = 63.dp)
                .requiredHeight(height = 14.dp)
        ) {
            Text(
                text = "Add new",
                color = Color(0xff161697),
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .fillMaxSize())
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 0.dp,
                        y = 1.dp)
                    .requiredSize(size = 13.dp)
            ) {
                Box(
                    modifier = Modifier
                        .requiredSize(size = 13.dp)
                        .clip(shape = CircleShape)
                        .background(color = Color(0xff161697)))
                Plus(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 2.25.dp,
                            y = 2.25.dp))
            }
        }
        Text(
            text = "Extra Curricular Activities",
            color = Color.Black,
            style = TextStyle(
                fontSize = 15.sp),
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 26.dp,
                    y = 1083.dp))
        Text(
            text = "You have not added any yet! ",
            color = Color.Black.copy(alpha = 0.51f),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 262.dp,
                    y = 1084.dp)
                .requiredWidth(width = 63.dp)
                .requiredHeight(height = 14.dp)
        ) {
            Text(
                text = "Add new",
                color = Color(0xff161697),
                style = TextStyle(
                    fontSize = 10.sp),
                modifier = Modifier
                    .fillMaxSize())
            Box(
                modifier = Modifier
                    .align(alignment = Alignment.TopStart)
                    .offset(x = 0.dp,
                        y = 1.dp)
                    .requiredSize(size = 13.dp)
            ) {
                Box(
                    modifier = Modifier
                        .requiredSize(size = 13.dp)
                        .clip(shape = CircleShape)
                        .background(color = Color(0xff161697)))
                Plus(
                    modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 2.25.dp,
                            y = 2.25.dp))
            }
        }
        Box(
            modifier = Modifier
                .align(alignment = Alignment.TopCenter)
                .offset(x = 0.dp,
                    y = 203.dp)
                .requiredWidth(width = 300.dp)
                .requiredHeight(height = 169.dp)
                .clip(shape = RoundedCornerShape(10.dp))
                .background(brush = Brush.linearGradient(
                    0f to Color(0xffee79e2),
                    1f to Color(0xff9747ff),
                    start = Offset(5f, 0f),
                    end = Offset(252f, 156f)))
                .border(border = BorderStroke(1.dp, Color.White),
                    shape = RoundedCornerShape(10.dp)))
        Text(
            text = " 7.5",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "2021 - 2025",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "7",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "B.Tech. Information Technology",
            color = Color(0xff161697),
            style = TextStyle(
                fontSize = 10.sp),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "DEPARTMENT :",
            color = Color.White,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "SEMESTER :",
            color = Color.White,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "CURRENT CGPA :",
            color = Color.White,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .fillMaxSize())
        Text(
            text = "ACADEMIC YEAR :",
            color = Color.White,
            style = TextStyle(
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold),
            modifier = Modifier
                .fillMaxSize())
        Property1Variant4(
            modifier = Modifier
                .align(alignment = Alignment.TopStart)
                .offset(x = 0.dp,
                    y = 1108.dp))
    }
}

@Composable
fun Calendar(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredWidth(width = 17.dp)
            .requiredHeight(height = 15.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.calender),
            contentDescription = "Rectangle",
            modifier = Modifier
                .requiredSize(size = 15.dp))
    }
}

@Composable
fun Plus(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .requiredSize(size = 8.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.plus),
            contentDescription = "Rectangle",
            modifier = Modifier
                .requiredSize(size = 8.dp))
    }
}

@Composable
fun Property1Variant4(modifier: Modifier = Modifier) {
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
            painter = painterResource(id = R.drawable.ellipse_6),
            contentDescription = "Ellipse 6",
            modifier = Modifier
                .fillMaxSize())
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
            painter = painterResource(id = R.drawable.person),
            contentDescription = "Rectangle",
            modifier = Modifier
                .fillMaxSize())
    }
}

@Preview(widthDp = 360, heightDp = 1182)
@Composable
fun ProfilePage1Preview() {
    ProfilePage1(Modifier)
}