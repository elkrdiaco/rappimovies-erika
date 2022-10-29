package com.argm.rappimovieserika.ui.view.activity

import android.content.Intent
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.core.content.ContextCompat
import com.argm.rappimovieserika.R
import com.argm.rappimovieserika.databinding.ActivityHome01Binding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHome01Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHome01Binding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        binding.rgButton.setOnCheckedChangeListener { radioGroup, i ->
            val detail = Intent(view.context, DetailActivity::class.java)
            view.context.startActivity(detail)
            when (radioGroup.checkedRadioButtonId){
                R.id.rbIdioma -> {
                    binding.rbIdioma.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);
                    binding.rbLanzamientos.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);

                    binding.rbIdioma.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))
                    binding.rbLanzamientos.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                }
                R.id.rbLanzamientos -> {
                    binding.rbIdioma.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.NORMAL);
                    binding.rbLanzamientos.setTypeface(Typeface.createFromAsset(assets, "fonts/poppins.ttf"), Typeface.BOLD);

                    binding.rbIdioma.setTextColor(ContextCompat.getColor(view.context,
                        R.color.white
                    ))
                    binding.rbLanzamientos.setTextColor(ContextCompat.getColor(view.context,
                        R.color.black
                    ))

                }
            }
        }
    }
}