package com.prd.ghviewer

import android.app.Application
import com.prd.ghviewer.data.AppContainer
import com.prd.ghviewer.data.DefaultAppContainer

class DictViewerApplication : Application()  {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}