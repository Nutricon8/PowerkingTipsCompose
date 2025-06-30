package com.codesui.powerkingtips.resources

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.codesui.powerkingtips.R
import com.codesui.powerkingtips.models.Routes
import com.codesui.powerkingtips.screens.AboutScreen
import com.codesui.powerkingtips.screens.DetailScreen
import com.codesui.powerkingtips.screens.TermsScreen
import com.codesui.powerkingtips.screens.TipsScreen
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun AppNavigation(runAds :() -> Unit, openAds: () -> Unit, rewardedAds : () -> Unit) {
    val navController = rememberNavController()

    val context = LocalContext.current
    var apiKey by remember { mutableStateOf("") }

    //Fetch API Key
    LaunchedEffect(Unit) {
        val db = FirebaseFirestore.getInstance()

        db.collection("configs")
            .document("configs")
            .get()
            .addOnSuccessListener { document ->
                apiKey = document?.getString("api_key") ?: context.getString(R.string.api_key)
            }
            .addOnFailureListener {
                apiKey = context.getString(R.string.api_key)
            }
    }

    NavHost(navController = navController, startDestination = Routes.promptScreen, builder ={
        composable(Routes.promptScreen) {
            NavDrawer(navController, runAds, openAds)
        }


        composable(Routes.aboutScreen) {
            AboutScreen(navController, runAds)
        }

        composable(Routes.tipsScreen) {
            TipsScreen(navController, openAds, rewardedAds, apiKey)
        }

        composable(Routes.termsScreen) {
            TermsScreen(navController, runAds)
        }

        composable(Routes.detailsScreen + "/{id}") {
            val id = it.arguments?.getString("id")
            DetailScreen(navController, runAds, id?: "323763", apiKey)
        }
    } )
}