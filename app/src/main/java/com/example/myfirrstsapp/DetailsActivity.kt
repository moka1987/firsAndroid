package com.example.myfirrstsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class DetailsActivity : AppCompatActivity() {
    private var basePrice: Double = 0.0
    private var discountedPrice: Double = 0.0
    private val expressFee = 1700.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        // მონაცემების მიღება: წინა გვერდიდან გადმოცემული ინფორმაცია უნდა გამოჩნდეს ეკრანზე.
        val name = intent.getStringExtra("EXTRA_NAME") ?: ""
        basePrice = intent.getDoubleExtra("EXTRA_PRICE", 0.0)
        val imageId = intent.getIntExtra("EXTRA_IMAGE", 0)

        // ფასდაკლების ლოგიკა: ავტომატურად გამოაკელით ნივთის საწყის ფასს 5%.
        discountedPrice = basePrice * 0.95

        findViewById<TextView>(R.id.tvBasePrice).text = String.format(Locale.US, "$%,.0f", basePrice)
        findViewById<ImageView>(R.id.ivDetailCar).setImageResource(imageId)
        
        val tvDetailName = findViewById<TextView>(R.id.tvDetailName)
        if (tvDetailName != null) {
            tvDetailName.text = name
        }

        val rgShipping = findViewById<RadioGroup>(R.id.rgShipping)
        
        // Initial update of the total price
        updateTotal()

        // მიწოდების პირობა: 
        // სტანდარტული მიწოდების შემთხვევაში ფასი არ იცვლება.
        // თუ მომხმარებელი აირჩევს „Express“ მიწოდებას, საბოლოო ფასს დაუმატეთ $1,700.
        rgShipping.setOnCheckedChangeListener { _, _ ->
            updateTotal()
        }

        // ნავიგაცია: „Pay“ (გადახდა) ღილაკზე დაჭერისას აპლიკაცია უნდა გადავიდეს დასრულების გვერდზე.
        findViewById<Button>(R.id.btnPay).setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateTotal() {
        val isExpress = findViewById<RadioButton>(R.id.rbExpress).isChecked
        val shippingCost = if (isExpress) expressFee else 0.0
        val total = discountedPrice + shippingCost
        
        // ჯამური ღირებულება: ეკრანზე მკაფიოდ უნდა ჩანდეს საბოლოო ჯამური თანხა ყველა ცვლილების გათვალისწინებით.
        findViewById<TextView>(R.id.tvTotalPrice).text = String.format(Locale.US, "$%,.0f", total)
    }
}
