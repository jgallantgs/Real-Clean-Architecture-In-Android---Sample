package com.denisbrandi.androidrealca.shared

import com.denisbrandi.androidrealca.cache.*
import com.denisbrandi.androidrealca.cart.di.CartComponentAssembler
import com.denisbrandi.androidrealca.httpclient.RealHttpClientProvider
import com.denisbrandi.androidrealca.product.di.ProductComponentAssembler
import com.denisbrandi.androidrealca.user.di.UserComponentAssembler
import com.denisbrandi.androidrealca.wishlist.di.WishlistComponentAssembler
import com.russhwolf.settings.NSUserDefaultsSettings
import kotlinx.serialization.KSerializer
import platform.Foundation.NSUserDefaults

class IosCacheProvider : CacheProvider {
    private val settings by lazy {
        NSUserDefaultsSettings(NSUserDefaults.standardUserDefaults)
    }

    override fun <T : Any> getCachedObject(
        fileName: String,
        serializer: KSerializer<T>,
        defaultValue: T
    ): CachedObject<T> {
        return RealCachedObject(fileName, settings, serializer, defaultValue)
    }

    override fun <T : Any> getFlowCachedObject(
        fileName: String,
        serializer: KSerializer<T>,
        defaultValue: T
    ): FlowCachedObject<T> {
        return RealFlowCachedObject(getCachedObject(fileName, serializer, defaultValue))
    }
}

class SharedFactory {
    private val httpClient by lazy { RealHttpClientProvider.getClient() }
    private val cacheProvider by lazy { IosCacheProvider() }

    val userComponent by lazy { UserComponentAssembler(httpClient, cacheProvider) }
    val productComponent by lazy { ProductComponentAssembler(httpClient) }
    val wishlistComponent by lazy { WishlistComponentAssembler(cacheProvider, userComponent.getUser) }
    val cartComponent by lazy { CartComponentAssembler(cacheProvider, userComponent.getUser) }
}
