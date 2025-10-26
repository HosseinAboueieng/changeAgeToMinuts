package com.example.myapplication

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat

val CHANGE_MILSECOND_TO_MINUTS=60000
val CHANGE_MINUTES_TO_YEAR=60*24*365
class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val buttonAddDate=findViewById<Button>(R.id.addButton)
        val textMinuts=findViewById<TextView>(R.id.minutsNumber)
        val status=findViewById<TextView>( R.id.textViewStatus)
        val  textDateNumber=findViewById<TextView>(R.id.dateNumber)
        val now= Calendar.getInstance().time
        val currentDate=SimpleDateFormat("dd/MM/yyyy")
        textDateNumber.setText(currentDate.format(now))
        buttonAddDate.setOnClickListener {
            val calendar= Calendar.getInstance()
            val day=calendar.get(Calendar.DAY_OF_MONTH)
            val month=calendar.get(Calendar.MONTH)
            val year=calendar.get(Calendar.YEAR)
            val datePicker= DatePickerDialog(this, DatePickerDialog.OnDateSetListener{view,year,month,dayofMonth ->
                val selectDateString="${dayofMonth}/${month+1}/${year}"
                val dateSimpleFormat= SimpleDateFormat("dd/MM/yyyy")
                val selectDate=dateSimpleFormat.parse(selectDateString)
                val selectedDateMinuts=selectDate.time/CHANGE_MILSECOND_TO_MINUTS
                val currentDateInMinuts=dateSimpleFormat.parse(dateSimpleFormat.format(System.currentTimeMillis())).time/CHANGE_MILSECOND_TO_MINUTS
                val ageInMinuts=currentDateInMinuts-selectedDateMinuts
                textDateNumber.setText(selectDateString)
                textMinuts.setText(ageInMinuts.toString())
                showStatus(ageInMinuts/CHANGE_MINUTES_TO_YEAR,status)
            }
            ,year,month,day)
            datePicker.datePicker.maxDate= System.currentTimeMillis()
            datePicker.show()
        }

    }

    fun showStatus(year: Long, status: TextView){
        when(year){
            in 0..3-> status.setText("طفولیت (۰ تا ۳ سالگی): انرژی و سرزندگی")
            in 4..6-> status.setText("بدو کودکی (۳ تا ۶ سالگی): بازیگوشی")
            in 7..8-> status.setText(" اواسط کودکی (۶ تا ۸ سالگی): تخیل")
            in 9..11-> status.setText("اواخر کودکی (۹ تا ۱۱ سالگی): ابتکار و خلاقیت")
            in 12..20-> status.setText(" نوجوانی و بلوغ (سن ۱۲ تا ۲۰ سالگی): شور و اشتیاق")
            in 20..35-> status.setText(" بدو جوانی (۲۰ تا ۳۵ سالگی): همت و پشتکار")
            in 36..50-> status.setText("میانسالی (۳۵ تا ۵۰ سالگی): تعمق و ژرف اندیشی")
            in 50..80-> status.setText(" بلوغ بزرگسالی (۵۰ تا ۸۰ سالگی): سخاوت و خیرخواهی")
            else -> status.setText("اواخر بزرگسالی (بالاتر از ۸۰ سالگی): خردمندی و فضیلت")
        }

    }
}