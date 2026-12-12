package com.ha8524129

import android.content.Context
import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

/**
 * Initial plugin entry point. Provider integrations will be added as independent,
 * source-permitted adapters; this placeholder intentionally does not claim to
 * stream third-party catalogues yet.
 */
class AllInOneMediaProvider : MainAPI() {
    override var mainUrl = "https://www.justwatch.com"
    override var name = "ALL IN ONE MEDIA (development)"
    override val hasMainPage = false
}

@CloudstreamPlugin
class AllInOneMediaPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(AllInOneMediaProvider())
    }
}
