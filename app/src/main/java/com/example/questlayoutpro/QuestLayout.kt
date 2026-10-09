package com.example.questlayoutpro

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable


fun cardwidget(
    @DrawableRes imageRes: Int,
    @DrawableRes secImageRes: Int,
    @StringRes nameRes: Int,
    @StringRes phoneNumRes: Int,
    @StringRes addressRes: Int,
    modifier: Modifier = Modifier,
    backgroundColor: Color = colorResource(id = R.color.card_0_bg)
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray)
    ) {
        Row(modifier = Modifier.padding(10.dp)) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
                    .padding(5.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = stringResource(id = nameRes),
                    fontSize = 30.sp,
                    fontFamily = FontFamily.Cursive,
                    color = Color.White,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Text(
                    text = stringResource(id = phoneNumRes),
                    fontSize = 15.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.Blue,
                    modifier = Modifier.padding(top = 5.dp)
                )

                Text(
                    text = stringResource(id = addressRes),
                    fontSize = 12.sp,
                    fontFamily = FontFamily.SansSerif,
                    color = Color.Yellow,
                    modifier = Modifier.padding(top = 5.dp)
                )

            }
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = painterResource(id = secImageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
                    .padding(5.dp)
            )

        }

    }

}

@Composable
fun MainLayout(modifier: Modifier) {
    Column(
        modifier = Modifier
            .padding(top = 75.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            stringResource(id = R.string.prodi),
            fontSize = 35.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            stringResource(id = R.string.univ),
            fontSize = 20.sp,
        )
        Spacer(modifier = Modifier.width(25.dp))
        cardwidget(
            imageRes = R.drawable.romli,
            nameRes = R.string.nama1,
            phoneNumRes = R.string.phone1,
            addressRes = R.string.alamat1,
            secImageRes = R.drawable.romli
        )
        cardwidget(
            imageRes = R.drawable.agus,
            nameRes = R.string.nama2,
            phoneNumRes = R.string.phone2,
            addressRes = R.string.alamat2,
            secImageRes = R.drawable.agus
        )
        cardwidget(
            imageRes = R.drawable.nasmi,
            nameRes = R.string.nama3,
            phoneNumRes = R.string.phone3,
            addressRes = R.string.alamat3,
            secImageRes = R.drawable.nasmi

        )
        cardwidget(
            imageRes = R.drawable.aji,
            nameRes = R.string.nama4,
            phoneNumRes = R.string.phone4,
            addressRes = R.string.alamat4,
            secImageRes = R.drawable.aji
        )
        cardwidget(
            imageRes = R.drawable.imron,
            nameRes = R.string.nama5,
            phoneNumRes = R.string.phone5,
            addressRes = R.string.alamat5,
            secImageRes = R.drawable.imron
        )

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                stringResource(id = R.string.copy),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 50.dp)
            )
        }

    }
}
