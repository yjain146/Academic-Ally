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
fun Submission() {
    // Box-215:40-SUBMISSION PAGE
    Box(
        contentAlignment = Alignment.TopStart,
        modifier = Modifier
            .background(Color(0xffffffff))
            .size(360.dp, 800.dp)
            .clipToBounds(),
    ) {
        // Text-215:41-Submission Task
        Text(
            modifier = Modifier
                .align(Alignment.TopStart)
                .wrapContentSize()
                .offset(x = 24.dp, y = 37.dp),
            text = "Submission Task",
            color = Color(0xff000000),
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Left,
            overflow = TextOverflow.Ellipsis,
        )
        // Box-215:42-assignment 1
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 15.dp, y = 86.dp)
                .size(330.dp, 347.dp),
        ) {
            // Empty-215:43-Rectangle 45
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(Color(0x4c79e0ee), RoundedCornerShape(10.dp))
                    .size(330.dp, 229.dp),
            )
            // Text-215:44-Cryptography & Network Security
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -22.5.dp, y = 36.719.dp)
                    .size(201.dp, 11.934.dp),
                text = "Cryptography & Network Security",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-219:92-ABCDEFG
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -4.5.dp, y = 317.dp)
                    .size(71.dp, 12.dp),
                text = "ABCDEFG",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:177-10 / 10
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -20.5.dp, y = 335.dp)
                    .size(39.dp, 12.dp),
                text = "10 / 10",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:175-07/09/2023
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -9.dp, y = 297.dp)
                    .size(62.dp, 12.dp),
                text = "07/09/2023",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-215:45-09/05/2024
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = 139.5.dp, y = 42.dp)
                    .size(33.dp, 5.508.dp),
                text = "09/05/2024",
                color = Color(0xff000000),
                fontSize = 5.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-215:46-Assignment 3
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -72.5.dp, y = 12.852.dp)
                    .size(101.dp, 11.934.dp),
                text = "Assignment 3",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-215:56-Remarks
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -123.5.dp, y = 266.dp)
                    .size(53.dp, 12.dp),
                text = "Remarks",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-219:91-Marks
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -123.5.dp, y = 334.dp)
                    .size(53.dp, 12.dp),
                text = "Marks",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:176-Verified by
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -114.dp, y = 316.dp)
                    .size(72.dp, 12.dp),
                text = "Verified by",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Text-232:174-Submitted Date
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = -103.5.dp, y = 298.dp)
                    .size(93.dp, 12.dp),
                text = "Submitted Date",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Left,
                overflow = TextOverflow.Ellipsis,
            )
            // Image-215:47-Clock
            Image(
                painter = painterResource(id = R.drawable.clock),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 277.dp, y = 41.dp)
                    .size(8.dp, 7.344.dp),
            )
            // Image-215:48-Ellipse 5
            Image(
                painter = painterResource(id = R.drawable.ellipse_6),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = 15.dp, y = 31.212.dp)
                    .size(12.5.dp, 11.475.dp),
            )
        }
        // Empty-215:50-Rectangle 49
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(x = 50.dp, y = 164.dp)
                .background(Color(0x7fa5f1e9), RoundedCornerShape(10.dp))
                .size(200.dp, 50.dp)
                .border(1.dp, Color(0xff79e0ee), RoundedCornerShape(10.dp)),
        )
        // Text-215:52-Write Something
        Text(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(x = 7.dp, y = 177.dp)
                .size(92.dp, 12.dp),
            text = "Write Something",
            color = Color(0xff000000),
            fontSize = 10.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Left,
            overflow = TextOverflow.Ellipsis,
        )
        // Text-215:55-Attach File
        Text(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(x = -109.5.dp, y = 198.dp)
                .size(47.dp, 12.dp),
            text = "Attach File",
            color = Color(0xff000000),
            fontSize = 8.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Left,
            overflow = TextOverflow.Ellipsis,
        )
        // Text-219:88-Mark as Done
        Text(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(x = -91.5.dp, y = 283.dp)
                .size(77.dp, 12.dp),
            text = "Mark as Done",
            color = Color(0xff000000),
            fontSize = 10.sp,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Left,
            overflow = TextOverflow.Ellipsis,
        )
        // Image-215:54-Attach
        Image(
            painter = painterResource(id = R.drawable.plus),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 62.dp, y = 175.dp)
                .size(16.dp, 16.dp),
        )
        // Box-219:85-submit Container
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(x = 0.dp, y = 231.dp)
                .size(60.dp, 20.dp),
        ) {
            // Empty-I219:85;215:58-Rectangle 50
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .background(Color(0xffffffff), RoundedCornerShape(10.dp))
                    .size(60.dp, 20.dp),
            )
            // Text-I219:85;215:57-Submit
            Text(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x = 0.dp, y = 4.dp)
                    .size(42.dp, 12.dp),
                text = "Submit",
                color = Color(0xff000000),
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
            )
        }
        // Image-219:100-TICK Container
//        Image(
//            painter = painterResource(id = R.drawable.image2_219100),
//            contentDescription = null,
//            contentScale = ContentScale.Fit,
//            modifier = Modifier
//                .align(Alignment.TopStart)
//                .offset(x = 34.dp, y = 284.dp)
//                .size(12.5.dp, 12.5.dp),
//        )
    }
}

@Preview(showBackground = true)
@Composable
fun CodiaMainViewPreview() {
    Submission()
}
