package org.delcom.pam_p3_ifs23037.helper

class ConstHelper {

    // Route Names
    enum class RouteNames(val path: String) {
        Home("home"),
        Products("products"),
        Profile("profile"),
        ProductDetail("product_detail/{name}");

        fun createRoute(name: String): String {
            return "product_detail/$name"
        }
    }
}