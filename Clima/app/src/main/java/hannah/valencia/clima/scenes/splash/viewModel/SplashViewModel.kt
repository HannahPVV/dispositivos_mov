package hannah.valencia.clima.scenes.splash.viewModel

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.lifecycle.ViewModel
import hannah.valencia.clima.scenes.splash.router.SplashRouter
import hannah.valencia.clima.scenes.splash.view.SplashActivity

class SplashViewModel (context: Context, activity: SplashActivity): ViewModel(){
    private val tag = SplashViewModel::class.java.simpleName
    private var router = SplashRouter(context, activity)

    // Metodo que se ejecuta para inicializar ViewModel
    init {
        countdown()
    }

    // Cuenta atras
    private fun countdown(){
        Log.i(tag, "Inicia cuenta atrás")
        // Usamos Looper.getMainLooper() para evitar que el Handler este obsoleto
        Handler(Looper.getMainLooper()).postDelayed({
            Log.i(tag, "Navegamos al login")
            this.router.routeToMainView()
        }, 2500)
    }
}
