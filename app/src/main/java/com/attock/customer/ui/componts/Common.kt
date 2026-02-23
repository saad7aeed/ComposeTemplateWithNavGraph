package com.attock.customer.ui.componts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.attock.customer.R
import com.attock.customer.common.theme.fonts
import com.attock.customer.common.theme.red
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.delay

@Composable
fun CustomButton(
    name: String,
    onButtonClick: () -> Unit,
    paddingTop: Int = 0,
    paddingHorizontal: Int = 0,
    modifier: Modifier,
    fontSize: TextUnit = 16.sp,
) {
    Button(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = paddingHorizontal.dp,
                end = paddingHorizontal.dp,
                top = paddingTop.dp
            ),
        elevation = ButtonDefaults.elevatedButtonElevation(
            defaultElevation = 8.dp, pressedElevation = 20.dp, focusedElevation = 20.dp
        ),
        shape = RectangleShape,
        // shape = RoundedCornerShape(30.dp),
        colors = ButtonDefaults.buttonColors(containerColor = red),
        onClick = onButtonClick
    ) {
        Text(
            text = name,
            style = TextStyle(
                fontSize = fontSize,
                color = Color.Black,
                fontFamily = fonts,
                fontWeight = FontWeight.W500
            )
        )
    }
}

@Composable
fun ViewPagerInCompose() {
    val pagerState = rememberPagerState()
    HorizontalPager(
        count = 3,  // Number of pages
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .padding(top = 30.dp)
    ) { page ->
        Image(
            painter = painterResource(id = R.drawable.background_image),
            contentDescription = null, // provide content description if needed
            modifier = Modifier
                .fillMaxWidth() // width fills the available space
                .height(300.dp)
                .background(Color.Transparent), // make the image background transparent
            contentScale = ContentScale.FillBounds // scale the image to fill the Box
        )
    }
}

@Composable
fun AutoSlidingPager() {
    val pagerState = rememberPagerState() // Pager state to manage page scrolling

    // Auto-slide effect
    LaunchedEffect(key1 = pagerState.currentPage) {
        // Delay for 2 seconds
        delay(2000)
        // Move to the next page, looping back to the first page when reaching the last
        val nextPage = (pagerState.currentPage + 1) % 3
        pagerState.animateScrollToPage(nextPage)
    }

    HorizontalPager(
        count = 3, // Number of pages in the pager
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .padding(top = 30.dp)
    ) { page ->
        Image(
            painter = painterResource(id = R.drawable.background_image),
            contentDescription = null, // provide content description if needed
            modifier = Modifier
                .fillMaxWidth() // width fills the available space
                .height(300.dp)
                .background(Color.Transparent), // make the image background transparent
            contentScale = ContentScale.FillBounds // scale the image to fill the Box
        )
    }
}

@Composable
fun Space(height: Int, width: Int) {
    Spacer(
        modifier = Modifier
            .height(height.dp)
            .width(width.dp)
    )
}