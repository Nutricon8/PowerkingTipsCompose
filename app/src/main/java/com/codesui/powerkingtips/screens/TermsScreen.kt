package com.codesui.powerkingtips.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.codesui.powerkingtips.R
import com.codesui.powerkingtips.ads.AdmobBanner
import com.codesui.powerkingtips.resources.TopBar
import com.farimarwat.composenativeadmob.nativead.BannerAdAdmobSmall
import com.farimarwat.composenativeadmob.nativead.rememberNativeAdState

@Composable
fun TermsScreen(navController: NavController, runAds: () -> Unit) {

    //get a context to use in the library
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val adState = rememberNativeAdState(
            context = context,
            adUnitId = context.getString(R.string.Native_Ad_Id)
        )
        TopBar(navController, stringResource(id = R.string.terms_of_service), runAds)
        Spacer(modifier = Modifier.height(10.dp))
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .weight(1f, false)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CardItem(
                modifier = Modifier,
                title = "Introduction",
                description = "Welcome to Powerking Tips. By downloading, installing, or using our mobile application, you agree to comply with and be bound by these Terms of Service. If you do not agree with these Terms, please do not use the App."
            )

            CardItem(
                modifier = Modifier,
                title = "Use of the App",
                description = "You must be at least 18 years old to use the App. By using the App, you represent and warrant that you are at least 18 years old."
            )

            CardItem(
                modifier = Modifier,
                title = "Insights and Predictions",
                description = "1. Purpose\nThe App provides football match insights and forecasts for informational and entertainment purposes. These insights are based on analysis of team form, performance, and statistics.\n\n2. No Guarantee\nWe do not guarantee the accuracy, completeness, or outcome of any prediction. Use of the insights is at your own discretion."
            )

            BannerAdAdmobSmall(loadedAd = adState)

            CardItem(
                modifier = Modifier,
                title = "Third-Party Services",
                description = "1. Advertisements\nThe App may display advertisements from third-party networks. We are not responsible for the content or accuracy of these ads.\n\n2. External Links\nThe App may contain links to other websites. These external sites are not operated by us, and we advise reviewing their privacy policies independently."
            )

            CardItem(
                modifier = Modifier,
                title = "Privacy Policy Overview",
                description = "We value your privacy. This section outlines how we collect, use, and safeguard your information while using Powerking Tips."
            )

            CardItem(
                modifier = Modifier,
                title = "Data Collection",
                description = "We collect only your device ID, which is used exclusively to serve relevant advertisements through third-party networks. No other personal information is collected or stored."
            )

            BannerAdAdmobSmall(loadedAd = adState)

            CardItem(
                modifier = Modifier,
                title = "Use of Collected Data",
                description = "Your device ID is used solely for delivering relevant ads. We do not sell, share, or store additional personal data."
            )

            CardItem(
                modifier = Modifier,
                title = "Data Security",
                description = "We implement reasonable measures to secure the limited data we collect. However, no system can be guaranteed 100% secure."
            )

            CardItem(
                modifier = Modifier,
                title = "Your Rights",
                description = "As we do not collect personal details beyond device ID, your rights to access, correct, or delete personal data are not applicable."
            )

            BannerAdAdmobSmall(loadedAd = adState)

            CardItem(
                modifier = Modifier,
                title = "Limitation of Liability",
                description = "We are not liable for any losses or damages arising from the use or inability to use the App, including service interruptions, errors, or unauthorized access."
            )

            CardItem(
                modifier = Modifier,
                title = "Updates to Terms",
                description = "We may revise our Terms or Privacy Policy occasionally. Any updates will be posted within the app. Continued use indicates acceptance of the revised terms."
            )

            CardItem(
                modifier = Modifier,
                title = "Contact Information",
                description = "For questions or concerns about this policy or the app, please reach out via the contact email provided on the store listing."
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "By using the App, you acknowledge that you have read, understood, and agree to be bound by these Terms of Service and Privacy Policy.",
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .padding(5.dp),
            )
        }

        AdmobBanner()
    }
}

@Composable
fun CardItem(modifier: Modifier, title: String, description: String) {
    val isDarkTheme = isSystemInDarkTheme()

    val textColor = if (isDarkTheme) Color.White else Color.Black
    val bgColor = if (isDarkTheme) Color.DarkGray else Color.White
    Card(
        modifier
            .padding(5.dp)
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(5.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = bgColor
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Box(
            modifier
                .padding(5.dp)
                .fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = title,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
                Spacer(modifier = modifier.height(5.dp))
                Text(
                    text = description,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Normal,
                    color = textColor
                )
            }
        }
    }
}