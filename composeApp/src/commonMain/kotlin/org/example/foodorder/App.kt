package org.example.foodorder

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import kotlinx.serialization.Serializable
import org.example.foodorder.auth.ui.CreateAccountScreen
import org.example.foodorder.auth.ui.LoginScreen
import org.example.foodorder.core.FoodOrderTypography
import org.example.foodorder.orders.cart.ui.CartScreen
import org.example.foodorder.orders.checkout.ui.CheckoutScreen
import org.example.foodorder.orders.checkout.ui.OrderConfirmedScreen
import org.example.foodorder.orders.checkout.ui.ReviewOrderScreen
import org.example.foodorder.orders.detail.ui.DetailScreen
import org.example.foodorder.orders.home.ui.BottomNavScreen
import org.example.foodorder.orders.home.ui.HomeScreen
import org.example.foodorder.profile.ui.AboutScreen
import org.example.foodorder.profile.ui.ForgetPasswordScreen
import org.example.foodorder.profile.ui.ResetPasswordScreen

@Composable
fun App() {

    val navController = rememberNavController()

    MaterialTheme(typography = FoodOrderTypography()) {
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Login,
//            startDestination = NavRoutes.About,
        ) {
            // Login Screen
            composable<NavRoutes.Login> {
                LoginScreen(
                    onTapLogIn = {
                        navController.navigate(NavRoutes.CreateAccount)
                    }
                )
            }

            // Create Account Screen
            composable<NavRoutes.CreateAccount> {
                CreateAccountScreen(onTapCreateAccount = {
                    navController.navigate(NavRoutes.Home)
                })
            }

            // Home Screen
            composable<NavRoutes.Home> {
                BottomNavScreen(
                    onTapFood = {
                        navController.navigate(NavRoutes.Detail)
                    },
                    onTapChangePassword = {
                        navController.navigate(NavRoutes.ForgetPassword)
                    },
                    onTapAboutUs = {
                        navController.navigate(NavRoutes.About)
                    }
                )
            }

            /// Detail Screen
            composable<NavRoutes.Detail> {
                DetailScreen(
                    onTapBack = {
                        navController.navigateUp();
                    },
                    onTapCart = {
                        navController.navigate(NavRoutes.Cart)
                    },
                )
            }

            // Cart Screen
            composable<NavRoutes.Cart> {
                CartScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                    onTapPlaceOrder = {
                        navController.navigate(NavRoutes.Checkout)
                    }
                )
            }

            // Checkout Screen
            composable<NavRoutes.Checkout> {
                CheckoutScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                    onTapReviewOrder = {
                        navController.navigate(NavRoutes.ReviewOrder)
                    },
                )
            }

            // Review Order
            composable<NavRoutes.ReviewOrder> {
                ReviewOrderScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                    onTapConfirmOrder = {
                        navController.navigate(NavRoutes.OrderConfirmed)
                    },
                )
            }

            // Order Confirmed
            composable<NavRoutes.OrderConfirmed> {
                OrderConfirmedScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                )
            }

            // Forget Password
            composable<NavRoutes.ForgetPassword> {
                ForgetPasswordScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                    onTapContinue = {
                        navController.navigate(NavRoutes.ResetPassword)
                    },
                )
            }

            // Reset Password
            composable<NavRoutes.ResetPassword> {
                ResetPasswordScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                )
            }

            // About
            composable<NavRoutes.About> {
                AboutScreen(
                    onTapBack = {
                        navController.navigateUp()
                    },
                )
            }
        }
    }
}

@Serializable
sealed class NavRoutes {
    @Serializable
    object Login

    @Serializable
    object CreateAccount

    @Serializable
    object Home

    @Serializable
    object Detail

    @Serializable
    object Cart

    @Serializable
    object Checkout

    @Serializable
    object ReviewOrder

    @Serializable
    object OrderConfirmed

    @Serializable
    object ForgetPassword

    @Serializable
    object ResetPassword

    @Serializable
    object About
}