package org.example.foodorder

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.room.RoomDatabase

import kotlinx.serialization.Serializable
import org.example.foodorder.auth.data.AuthRepository
import org.example.foodorder.auth.ui.CreateAccountRoute
import org.example.foodorder.auth.ui.LoginRoute
import org.example.foodorder.auth.viewmodel.LoginViewModel
import org.example.foodorder.auth.viewmodel.RegisterViewModel
import org.example.foodorder.core.FoodOrderTypography
import org.example.foodorder.core.persistence.AppDatabase
import org.example.foodorder.core.persistence.AppDatabaseProvider
import org.example.foodorder.orders.cart.ui.CartRoute
import org.example.foodorder.orders.cart.viewmodel.CartViewModel
import org.example.foodorder.orders.cart.viewmodel.GetDeliAddressesAndPaymentViewModel
import org.example.foodorder.orders.checkout.ui.CheckoutRoute
import org.example.foodorder.orders.checkout.ui.OrderConfirmedScreen
import org.example.foodorder.orders.checkout.ui.ReviewOrderRoute
import org.example.foodorder.orders.checkout.ui.ReviewOrderScreen
import org.example.foodorder.orders.checkout.viewmodel.CheckoutViewModel
import org.example.foodorder.orders.checkout.viewmodel.ReviewOrderViewModel
import org.example.foodorder.orders.checkout.viewmodel.SubmitOrderViewModel
import org.example.foodorder.orders.detail.ui.DetailRoute
import org.example.foodorder.orders.home.ui.BottomNavRoute
import org.example.foodorder.orders.detail.viewmodel.DetailViewModel
import org.example.foodorder.orders.home.viewmodel.HomeViewModel
import org.example.foodorder.orders.home.viewmodel.OrderViewModel
import org.example.foodorder.profile.ui.AboutScreen
import org.example.foodorder.profile.ui.ForgetPasswordScreen
import org.example.foodorder.profile.ui.ResetPasswordScreen

@Composable
fun App(databaseBuilder: RoomDatabase.Builder<AppDatabase>) {

    AppDatabaseProvider.initializeDatabase(databaseBuilder)

    var isAuthenticated by remember { mutableStateOf<Boolean?>(null) }

    LaunchedEffect(Unit) {
        /// nwn123@gmail.com, 123456

        val userVo = AuthRepository.getCurrentUser()
        println("Current User is ======> $userVo")
        isAuthenticated = userVo != null

        /// Order Repository
//        val result = OrderRepository.getDeliAddressesAndPaymentMethods()
//
//        println("RESULT IS ======> $result")
    }


    val navController = rememberNavController()

    MaterialTheme(typography = FoodOrderTypography()) {
        isAuthenticated?.let {
            NavHost(
                navController = navController,
                startDestination = if (isAuthenticated
                        ?: false
                ) NavRoutes.Home else NavRoutes.Login,
//            startDestination = NavRoutes.Cart,
            ) {
                // Login Screen
                composable<NavRoutes.Login> {

                    val loginViewModel = viewModel { LoginViewModel() }

                    LoginRoute(
                        viewModel = loginViewModel,
                        onNavigateHomeScreen = {
                            navController.navigate(NavRoutes.Home) {
                                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                            }
                        },
                        onNavigateRegisterScreen = {
                            navController.navigate(NavRoutes.CreateAccount);
                        },
                    )
                }

                // Create Account Screen
                composable<NavRoutes.CreateAccount> {

                    val registerViewModel = viewModel { RegisterViewModel() }

                    CreateAccountRoute(
                        viewModel = registerViewModel,
                        navigateToHome = {
                            navController.navigate(NavRoutes.Home) {
                                popUpTo(navController.graph.startDestinationId) {
                                    inclusive = true
                                }
                            }
                        },
                    )
                }

                // Home Screen
                composable<NavRoutes.Home> {

                    val homeViewModel = viewModel { HomeViewModel()}
                    val orderViewModel = viewModel { OrderViewModel() }

                    BottomNavRoute(
                        homeViewModel = homeViewModel,
                        orderViewModel = orderViewModel,
                        onTapRestaurant = {
                            navController.navigate(NavRoutes.Detail(it))
                        },
                        onTapChangePassword = {
                            navController.navigate(NavRoutes.ForgetPassword)
                        },
                        onTapAboutUs = {
                            navController.navigate(NavRoutes.About)
                        },
                        onTapCart = {
                            navController.navigate(NavRoutes.Cart)
                        }
                    )
                }

                /// Detail Screen
                composable<NavRoutes.Detail> { backstackEntry ->
                    val args = backstackEntry.toRoute<NavRoutes.Detail>()
                    val restaurantId = args.restaurantId

                    val detailViewModel = viewModel {
                        DetailViewModel(restaurantId = restaurantId)
                    }

                    DetailRoute(
                        viewModel = detailViewModel,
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

                    val cartViewModel = viewModel { CartViewModel() }
                    val getDeliAddressesAndPaymentViewModel =
                        viewModel { GetDeliAddressesAndPaymentViewModel() }

                    CartRoute(
                        viewModel = cartViewModel,
                        getDeliAddressesAndPaymentViewModel = getDeliAddressesAndPaymentViewModel,
                        onTapBack = {
                            navController.navigateUp()
                        },
                        onTapBackHome = {
                            navController.navigate(NavRoutes.Home) {
                                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                            }
                        },
                        navigateToCheckout = {
                            navController.navigate(NavRoutes.Checkout)
                        },
                        navigateToReviewOrder = {
                            navController.navigate(NavRoutes.ReviewOrder)
                        },
                    )
                }

                // Checkout Screen
                composable<NavRoutes.Checkout> {
                    val checkoutViewModel = viewModel { CheckoutViewModel() }

                    CheckoutRoute(
                        viewModel = checkoutViewModel,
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

                    val reviewOrderViewModel = viewModel { ReviewOrderViewModel() }
                    val submitOrderViewModel = viewModel { SubmitOrderViewModel() }

                    ReviewOrderRoute(
                        reviewOrderViewModel = reviewOrderViewModel,
                        submitOrderViewModel = submitOrderViewModel,
                        onTapBack = {
                            navController.navigateUp()
                        },
                        navigateConfirmedOrder = {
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
                        backToHome = {
                            navController.navigate(NavRoutes.Home) {
                                popUpTo(navController.graph.startDestinationId) { inclusive = true }
                            }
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
        } ?: run {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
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
    data class Detail(val restaurantId: Int)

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