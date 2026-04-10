package com.example.kindi_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find our views-->via their ID's
        val healthy_recipes=findViewById<Button>(R.id.healthy_recipes)
        healthy_recipes.setOnClickListener {
            val intent= Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)

        }
        val nutrition_advice=findViewById<Button>(R.id.nutrition_advice)
        nutrition_advice.setOnClickListener {
            val intent= Intent(applicationContext, NutritionAdvice::class.java)
            startActivity(intent)
        }
        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val intent= Intent(applicationContext,meditation::class.java)
            startActivity(intent)
        }
        val hydrationAdvice=findViewById<Button>(R.id.hydration_alert)
        hydrationAdvice.setOnClickListener {
            val intent= Intent(applicationContext,hydrationAdvice::class.java)
            startActivity(intent)
        }
        val startExercise=findViewById<Button>(R.id.start_exercise)
        startExercise.setOnClickListener {
            val intent= Intent(applicationContext,startExercise::class.java)
            startActivity(intent)
        }
        val dailyMotivation=findViewById<Button>(R.id.daily_motivation)
        dailyMotivation.setOnClickListener {
            val intent=Intent(applicationContext,dailyMotivation::class.java)
            startActivity(intent)
        }
        val weeklyGoals=findViewById<Button>(R.id.weekly_goals)
        weeklyGoals.setOnClickListener {
            val intent=Intent(applicationContext,weeklyGoals::class.java)
            startActivity(intent)
        }
        val checkProgress=findViewById<Button>(R.id.check_progress)
        checkProgress.setOnClickListener {
            val intent= Intent(applicationContext,checkProgress::class.java)
            startActivity(intent)
        }
    }
}