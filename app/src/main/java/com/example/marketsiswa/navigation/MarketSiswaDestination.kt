package com.example.marketsiswa.navigation

sealed class MarketSiswaDestination(val route: String) {
    data object Welcome : MarketSiswaDestination("welcome")
    data object SignIn : MarketSiswaDestination("sign_in")
    data object SignUp : MarketSiswaDestination("sign_up")
    data object OtpVerification : MarketSiswaDestination("otp_verification")
    data object ForgotPassword : MarketSiswaDestination("forgot_password")
    data object ResetPassword : MarketSiswaDestination("reset_password")
    data object Home : MarketSiswaDestination("home")
    data object Search : MarketSiswaDestination("search")
    data object ProductDetail : MarketSiswaDestination("product_detail/{productId}") {
        const val productIdArg = "productId"

        fun createRoute(productId: String): String = "product_detail/$productId"
    }

    data object Cart : MarketSiswaDestination("cart")
    data object Address : MarketSiswaDestination("address")
    data object PaymentMethod : MarketSiswaDestination("payment_method")
    data object Checkout : MarketSiswaDestination("checkout")
    data object OrderSuccess : MarketSiswaDestination("order_success")
    data object OrderFailed : MarketSiswaDestination("order_failed")
    data object Wishlist : MarketSiswaDestination("wishlist")
    data object Profile : MarketSiswaDestination("profile")
}
