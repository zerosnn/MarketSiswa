package com.example.marketsiswa

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.marketsiswa.data.MockMarketData
import com.example.marketsiswa.navigation.MarketSiswaDestination
import com.example.marketsiswa.screens.AddressScreen
import com.example.marketsiswa.screens.AuthScreen
import com.example.marketsiswa.screens.CartScreen
import com.example.marketsiswa.screens.CheckoutScreen
import com.example.marketsiswa.screens.ForgotPasswordScreen
import com.example.marketsiswa.screens.HomeScreen
import com.example.marketsiswa.screens.OrderFailedScreen
import com.example.marketsiswa.screens.OrderSuccessScreen
import com.example.marketsiswa.screens.OtpVerificationScreen
import com.example.marketsiswa.screens.PaymentMethodScreen
import com.example.marketsiswa.screens.ProductDetailScreen
import com.example.marketsiswa.screens.ProfileScreen
import com.example.marketsiswa.screens.ResetPasswordScreen
import com.example.marketsiswa.screens.SearchScreen
import com.example.marketsiswa.screens.SignupScreen
import com.example.marketsiswa.screens.WelcomeScreen
import com.example.marketsiswa.screens.WishlistScreen
import com.example.marketsiswa.ui.components.BottomNavItem
import com.example.marketsiswa.ui.components.BottomNavigationBar

@Composable
fun MarketSiswaApp() {
    val navController = rememberNavController()
    var selectedBottomNavItem by remember { mutableStateOf<BottomNavItem>(BottomNavItem.Home) }
    var showBottomNav by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            if (showBottomNav) {
                BottomNavigationBar(
                    selectedItem = selectedBottomNavItem,
                    onItemSelected = { item ->
                        selectedBottomNavItem = item
                        when (item) {
                            BottomNavItem.Home -> navController.navigate(MarketSiswaDestination.Home.route) {
                                popUpTo(MarketSiswaDestination.Home.route) { inclusive = true }
                            }
                            BottomNavItem.Search -> navController.navigate(MarketSiswaDestination.Search.route)
                            BottomNavItem.Cart -> navController.navigate(MarketSiswaDestination.Cart.route)
                            BottomNavItem.Wishlist -> navController.navigate(MarketSiswaDestination.Wishlist.route)
                            BottomNavItem.Profile -> navController.navigate(MarketSiswaDestination.Profile.route)
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MarketSiswaDestination.Welcome.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MarketSiswaDestination.Welcome.route) {
                showBottomNav = false
                WelcomeScreen(
                    onGetStarted = {
                        navController.navigate(MarketSiswaDestination.SignIn.route)
                    }
                )
            }
            composable(MarketSiswaDestination.SignIn.route) {
                showBottomNav = false
                AuthScreen(
                    title = "Masuk ke akunmu",
                    subtitle = "Gunakan akun contoh untuk versi awal aplikasi.",
                    primaryActionText = "Masuk",
                    secondaryActionText = "Kembali",
                    onPrimaryAction = {
                        navController.navigate(MarketSiswaDestination.Home.route)
                    },
                    onSecondaryAction = {
                        navController.popBackStack(MarketSiswaDestination.Welcome.route, inclusive = false)
                    },
                    onForgotPassword = {
                        navController.navigate(MarketSiswaDestination.ForgotPassword.route)
                    },
                    onSignup = {
                        navController.navigate(MarketSiswaDestination.SignUp.route)
                    }
                )
            }
            composable(MarketSiswaDestination.SignUp.route) {
                showBottomNav = false
                SignupScreen(
                    onSignupSuccess = {
                        navController.navigate(MarketSiswaDestination.OtpVerification.route)
                    },
                    onBackToSignIn = {
                        navController.popBackStack()
                    }
                )
            }
            composable(MarketSiswaDestination.OtpVerification.route) {
                showBottomNav = false
                OtpVerificationScreen(
                    onVerificationSuccess = {
                        navController.navigate(MarketSiswaDestination.Home.route) {
                            popUpTo(MarketSiswaDestination.Welcome.route) { inclusive = true }
                        }
                    },
                    onBackToSignup = {
                        navController.popBackStack()
                    }
                )
            }
            composable(MarketSiswaDestination.ForgotPassword.route) {
                showBottomNav = false
                ForgotPasswordScreen(
                    onSendReset = {
                        navController.navigate(MarketSiswaDestination.ResetPassword.route)
                    },
                    onBackToSignIn = {
                        navController.popBackStack()
                    }
                )
            }
            composable(MarketSiswaDestination.ResetPassword.route) {
                showBottomNav = false
                ResetPasswordScreen(
                    onResetSuccess = {
                        navController.popBackStack(MarketSiswaDestination.SignIn.route, inclusive = false)
                    },
                    onBackToSignIn = {
                        navController.popBackStack()
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.Home.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = true
                selectedBottomNavItem = BottomNavItem.Home
                HomeScreen(
                    onProductSelected = { product ->
                        navController.navigate(MarketSiswaDestination.ProductDetail.createRoute(product.id))
                    },
                    onCartClick = {
                        navController.navigate(MarketSiswaDestination.Cart.route)
                    },
                    onBackToWelcome = {
                        navController.popBackStack(MarketSiswaDestination.Welcome.route, inclusive = false)
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.Search.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = true
                selectedBottomNavItem = BottomNavItem.Search
                SearchScreen(
                    onProductSelected = { product ->
                        navController.navigate(MarketSiswaDestination.ProductDetail.createRoute(product.id))
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.ProductDetail.route,
                arguments = listOf(navArgument(MarketSiswaDestination.ProductDetail.productIdArg) { type = NavType.StringType })
            ) { backStackEntry ->
                showBottomNav = false
                val productId = backStackEntry.arguments?.getString(MarketSiswaDestination.ProductDetail.productIdArg).orEmpty()
                val product = MockMarketData.productById(productId) ?: MockMarketData.featuredProducts.first()

                ProductDetailScreen(
                    product = product,
                    onAddToCart = {
                        navController.navigate(MarketSiswaDestination.Cart.route)
                    },
                    onViewCart = {
                        navController.navigate(MarketSiswaDestination.Cart.route)
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.Cart.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = true
                selectedBottomNavItem = BottomNavItem.Cart
                CartScreen(
                    onCheckout = {
                        navController.navigate(MarketSiswaDestination.Address.route)
                    },
                    onContinueShopping = {
                        navController.popBackStack(MarketSiswaDestination.Home.route, inclusive = false)
                    }
                )
            }
            composable(MarketSiswaDestination.Address.route) {
                showBottomNav = false
                AddressScreen(
                    onAddressSaved = {
                        navController.navigate(MarketSiswaDestination.PaymentMethod.route)
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
            composable(MarketSiswaDestination.PaymentMethod.route) {
                showBottomNav = false
                PaymentMethodScreen(
                    onMethodSaved = {
                        navController.navigate(MarketSiswaDestination.Checkout.route)
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.Checkout.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = false
                CheckoutScreen(
                    onPlaceOrder = {
                        navController.navigate(MarketSiswaDestination.OrderSuccess.route)
                    },
                    onSimulateFailure = {
                        navController.navigate(MarketSiswaDestination.OrderFailed.route)
                    },
                    onBackToCart = {
                        navController.popBackStack()
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.OrderSuccess.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = false
                OrderSuccessScreen(
                    onContinueShopping = {
                        navController.popBackStack(MarketSiswaDestination.Home.route, inclusive = false)
                    },
                    onViewFailureState = {
                        navController.navigate(MarketSiswaDestination.OrderFailed.route)
                    }
                )
            }
            composable(MarketSiswaDestination.OrderFailed.route) {
                showBottomNav = false
                OrderFailedScreen(
                    onRetryCheckout = {
                        navController.popBackStack(MarketSiswaDestination.Checkout.route, inclusive = false)
                    },
                    onBackHome = {
                        navController.popBackStack(MarketSiswaDestination.Home.route, inclusive = false)
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.Wishlist.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = true
                selectedBottomNavItem = BottomNavItem.Wishlist
                WishlistScreen(
                    onProductSelected = { product ->
                        navController.navigate(MarketSiswaDestination.ProductDetail.createRoute(product.id))
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    onAddToCart = { product ->
                        navController.navigate(MarketSiswaDestination.Cart.route)
                    }
                )
            }
            composable(
                route = MarketSiswaDestination.Profile.route,
                enterTransition = { fadeIn() },
                exitTransition = { fadeOut() }
            ) {
                showBottomNav = true
                selectedBottomNavItem = BottomNavItem.Profile
                ProfileScreen(
                    onBackToHome = {
                        navController.navigate(MarketSiswaDestination.Home.route)
                    },
                    onLogout = {
                        navController.navigate(MarketSiswaDestination.SignIn.route) {
                            popUpTo(MarketSiswaDestination.Home.route) { inclusive = true }
                        }
                        showBottomNav = false
                    }
                )
            }
        }
    }
}
