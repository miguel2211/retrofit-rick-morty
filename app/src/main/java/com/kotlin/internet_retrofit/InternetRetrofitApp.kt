package com.kotlin.internet_retrofit

import android.app.Application
import com.kotlin.internet_retrofit.di.RetrofitModule

class InternetRetrofitApp : Application() {
    override fun onCreate() {
        super.onCreate()
        RetrofitModule.init(this)
    }
}
