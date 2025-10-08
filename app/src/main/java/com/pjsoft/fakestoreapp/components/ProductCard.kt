package com.pjsoft.fakestoreapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.pjsoft.fakestoreapp.models.Product
import com.pjsoft.fakestoreapp.models.Rating
import com.pjsoft.fakestoreapp.ui.theme.DarkIndigo
import com.pjsoft.fakestoreapp.ui.theme.FakeStoreAppTheme
import com.pjsoft.fakestoreapp.ui.theme.Indigo
import com.pjsoft.fakestoreapp.ui.theme.Orange
import com.pjsoft.fakestoreapp.ui.theme.Purple40
import com.pjsoft.fakestoreapp.ui.theme.PurpleGrey40

@Composable
fun ProductCard(product: Product, onClick: () -> Unit){
    Row(
        modifier = Modifier
            .padding(end = 10.dp, bottom = 10.dp)
            .clip(RoundedCornerShape(18.dp))
            .fillMaxWidth()
            .height(280.dp)
            .background(Indigo)
            .padding(5.dp)
            .clickable {
                onClick()
            },
        verticalAlignment = Alignment.CenterVertically
    ){
        AsyncImage(
            model = product.image,
            contentDescription = product.title,
            modifier = Modifier
                .size(200.dp)
                .background(Color.Transparent),
            contentScale = ContentScale.Inside
        )
        Column(
            modifier = Modifier
                .padding(start = 15.dp)
                .weight(1f)
        ) {
            Text(
                text = product.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                modifier = Modifier
                    .padding(top = 5.dp, bottom = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = product.category,
                    color = Orange,
                    fontSize = 15.sp,
                    modifier = Modifier
                        .weight(2f)
                )

                Text(
                    text = "${product.rating.rate}",
                    color = Orange,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .weight(1f)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkIndigo)
                    .padding(5.dp),
            ) {
                Text(
                    text = "$ ${product.price}",
                    color = Orange,
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp
                )
            }
        }
    }
}

@Preview
@Composable
fun ProductCardPreview(){
    FakeStoreAppTheme {
        ProductCard(
            product =
             Product(
                id = 1,
                title = "Camiseta de prueba",
                price = 19.99,
                description = "Camiseta cómoda y de alta calidad.",
                category = "Ropa",
                image = "https://ejemplo.com/camiseta.png",
                rating = Rating(rate = 4.5, count = 120),

            ),
            onClick = {}

        )
    }
}