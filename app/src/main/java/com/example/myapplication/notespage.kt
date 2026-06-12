package com.example.myapplication


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by codia-figma
 */
@Composable
fun notespage() {
    // Box-232:204-notes page
    Box(
        contentAlignment = Alignment.TopStart,
        modifier = Modifier
            .background(Color(0xffffffff))
            .size(360.dp, 800.dp)
            .clipToBounds(),
    ) {
        // Text-232:206-OBM752 Notes / Materials
        Text(
            modifier = Modifier
                .align(Alignment.TopStart)
                .wrapContentSize()
                .offset(x = 24.dp, y = 37.dp),
            text = "OBM752 Notes / Materials",
            color = Color(0xff000000),
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Left,
            overflow = TextOverflow.Ellipsis,
        )
        // Box-232:207-assignment 5
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 15.dp, y = 91.dp)
                .size(330.dp, 80.dp),
        ) {
            // Empty-232:208-Rectangle 45
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(Color(0x7fa5f1e9), RoundedCornerShape(10.dp))
                    .size(330.dp, 80.dp),
            )
            // Text-232:209-Overview of Hospital Administration
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -23.5.dp, y = 40.dp)
                    .width(199.dp),
                text = "Overview of Hospital Administration",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:211-Unit 1
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -72.5.dp, y = 14.dp)
                    .width(101.dp),
                text = "Unit 1",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Image-232:212-Ellipse 5
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 15.dp, y = 34.dp)
                    .size(12.5.dp, 12.5.dp),
            )
        }
        // Box-232:216-assignment 6
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 15.dp, y = 194.dp)
                .size(330.dp, 80.dp),
        ) {
            // Empty-232:217-Rectangle 45
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(Color(0x7fa5f1e9), RoundedCornerShape(10.dp))
                    .size(330.dp, 80.dp),
            )
            // Text-232:218-Human Resource Management in Hospital
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -7.5.dp, y = 40.dp)
                    .width(231.dp),
                text = "Human Resource Management in Hospital",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:219-Unit 2
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -72.5.dp, y = 14.dp)
                    .width(101.dp),
                text = "Unit 2",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Image-232:220-Ellipse 5
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 15.dp, y = 34.dp)
                    .size(12.5.dp, 12.5.dp),
            )
        }
        // Box-232:223-assignment 7
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 15.dp, y = 297.dp)
                .size(330.dp, 80.dp),
        ) {
            // Empty-232:224-Rectangle 45
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(Color(0x7fa5f1e9), RoundedCornerShape(10.dp))
                    .size(330.dp, 80.dp),
            )
            // Text-232:225-Recruitment and Training
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -23.5.dp, y = 40.dp)
                    .width(199.dp),
                text = "Recruitment and Training",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:226-Unit 3
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -72.5.dp, y = 14.dp)
                    .width(101.dp),
                text = "Unit 3",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Image-232:227-Ellipse 5
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 15.dp, y = 34.dp)
                    .size(12.5.dp, 12.5.dp),
            )
        }
        // Box-232:230-assignment 8
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 15.dp, y = 400.dp)
                .size(330.dp, 80.dp),
        ) {
            // Empty-232:231-Rectangle 45
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(Color(0x7fa5f1e9), RoundedCornerShape(10.dp))
                    .size(330.dp, 80.dp),
            )
            // Text-232:232-Supportive Services
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -23.5.dp, y = 40.dp)
                    .width(199.dp),
                text = "Supportive Services",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:233-Unit 4
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -72.5.dp, y = 14.dp)
                    .width(101.dp),
                text = "Unit 4",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Image-232:234-Ellipse 5
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 15.dp, y = 34.dp)
                    .size(12.5.dp, 12.5.dp),
            )
        }
        // Box-232:237-assignment 9
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 15.dp, y = 503.dp)
                .size(330.dp, 80.dp),
        ) {
            // Empty-232:238-Rectangle 45
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(Color(0x7fa5f1e9), RoundedCornerShape(10.dp))
                    .size(330.dp, 80.dp),
            )
            // Text-232:239-Communication and Safety Aspects in Hospital
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -7.5.dp, y = 40.dp)
                    .width(231.dp),
                text = "Communication and Safety Aspects in Hospital",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:240-Unit 5
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .wrapContentHeight()
                    .offset(x = -72.5.dp, y = 14.dp)
                    .width(101.dp),
                text = "Unit 5",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Image-232:241-Ellipse 5
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 15.dp, y = 34.dp)
                    .size(12.5.dp, 12.5.dp),
            )
        }
        // Image-232:215-Down arrow
        Image(
            painter = painterResource(id = R.drawable.down_arrow),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 306.dp, y = 122.dp)
                .size(16.dp, 16.dp),
        )
        // Image-232:235-Down arrow
        Image(
            painter = painterResource(id = R.drawable.down_arrow),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 306.dp, y = 431.dp)
                .size(16.dp, 16.dp),
        )
        // Image-232:228-Down arrow
        Image(
            painter = painterResource(id = R.drawable.down_arrow),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 306.dp, y = 328.dp)
                .size(16.dp, 16.dp),
        )
        // Image-232:242-Down arrow
        Image(
            painter = painterResource(id = R.drawable.down_arrow),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 306.dp, y = 534.dp)
                .size(16.dp, 16.dp),
        )
        // Image-232:221-Down arrow
        Image(
            painter = painterResource(id = R.drawable.down_arrow),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 306.dp, y = 225.dp)
                .size(16.dp, 16.dp),
        )
        // Box-427:112-navigation bar Container
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 0.dp, y = 726.dp)
                .size(360.dp, 74.dp),
        ) {
            // Empty-I427:112;200:225-Rectangle 46
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 0.dp, y = 26.dp)
                    .size(360.dp, 48.dp),
            )
            // Image-I427:112;200:226-Rectangle
            Image(
                painter = painterResource(id = R.drawable.home),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 290.dp, y = 38.dp)
                    .size(24.dp, 24.dp),
            )
            // Image-I427:112;200:227-Rectangle
            Image(
                painter = painterResource(id = R.drawable.book),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 207.dp, y = 38.dp)
                    .size(24.dp, 24.dp),
            )
            // Image-I427:112;200:229-Ellipse 6
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 108.dp, y = 0.dp)
//                    .advancedShadow(color = Color(0xff9747ff), alpha = 1f, cornersRadius = 0.dp, shadowBlurRadius = 4.dp, offsetX = 0.dp, offsetY = 4.dp)
                    .size(50.dp, 50.dp),
            )
            // Image-I427:112;200:228-Rectangle
            Image(
                painter = painterResource(id = R.drawable.search),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 123.dp, y = 10.dp)
                    .size(20.dp, 20.dp),
            )
            // Image-I427:112;200:230-Rectangle
            Image(
                painter = painterResource(id = R.drawable.person),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 49.dp, y = 38.dp)
                    .size(24.dp, 24.dp),
            )
        }
    }
}


@Preview()
@Composable
fun notespag() {
    notespage()
}
