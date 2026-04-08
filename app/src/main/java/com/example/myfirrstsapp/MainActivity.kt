package com.example.myfirrstsapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main1)

        val mainView = findViewById<LinearLayout>(R.id.main)
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        // 1. BMW
        findViewById<LinearLayout>(R.id.layoutBmw).setOnClickListener {
            goToDetailsPage("BMW M3 (F80 generation)", 38000.0, R.drawable.bmwm3)
        }

        // 2. Mercedes
        findViewById<LinearLayout>(R.id.layoutMercedes).setOnClickListener {
            goToDetailsPage("Mercedes-Benz CLA-Class", 46400.0, R.drawable.mercedes)
        }

        // 3. Porsche
        findViewById<LinearLayout>(R.id.layoutPorsche).setOnClickListener {
            goToDetailsPage("Porsche 911 GT3 RS", 189000.0, R.drawable.porsche)
        }

        // 4. Ferrari
        findViewById<LinearLayout>(R.id.layoutFerrari).setOnClickListener {
            goToDetailsPage("Ferrari 488 Spider", 260000.0, R.drawable.ferrari)
        }
    }


    private fun goToDetailsPage(name: String, price: Double, imageId: Int) {
        val intent = Intent(this@MainActivity, DetailsActivity::class.java)
        intent.putExtra("EXTRA_NAME", name)
        intent.putExtra("EXTRA_PRICE", price)
        intent.putExtra("EXTRA_IMAGE", imageId)
        startActivity(intent)
    }
}
