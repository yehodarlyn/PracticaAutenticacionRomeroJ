package romero.jonathan.practicaautenticacionromeroj

import romero.jonathan.practicaautenticacionromeroj.presentation.initial.InitialScreen
import romero.jonathan.practicaautenticacionromeroj.presentation.login.LoginScreen
import romero.jonathan.practicaautenticacionromeroj.presentation.signup.SignUpScreen
import romero.jonathan.practicaautenticacionromeroj.presentation.home.HomeScreen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.runtime.remember

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth
) {

    val startDestination = remember(auth) {
        if (auth.currentUser == null) "initial" else "home"
    }
    val navigateToHome: () -> Unit = {
        navHostController.navigate("home") {
            popUpTo("initial") { inclusive = true }
            launchSingleTop = true
        }
    }

    NavHost(navController = navHostController, startDestination = startDestination) {
        composable("initial") {
            InitialScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") }
            )
        }
        composable("logIn") { LoginScreen(auth, navigateToHome) }
        composable("signUp") { SignUpScreen(auth, navigateToHome) }
        composable("home") { HomeScreen() }
    }
}
