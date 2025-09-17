package com.example.yungmanpr18

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
    fun click(view: View){
        val snackbar=Snackbar.make(view,"Hello Android", Snackbar.LENGTH_LONG);
        snackbar.setActionTextColor(Color.BLUE);
        snackbar.setAction("Next...")
        {
            Toast.makeText(this,"Next clicked!", Toast.LENGTH_SHORT).show()
        }
        snackbar.show()

    }
}