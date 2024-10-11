package com.example.phase2_1

import android.os.Bundle
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.replace
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.phase2_1.databinding.ActivityMainBinding
import com.example.phase2_1.ui.exercise.ExerciseFragment
import com.example.phase2_1.ui.nutri.NutriFragment
import com.example.phase2_1.ui.profile.ProfileFragment
import com.example.phase2_1.ui.userinfo.UserInfoFragment
import com.example.phase2_1.ui.workout.WorkoutFragment

class MainActivity : AppCompatActivity() {

    lateinit var activityMainBinding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(activityMainBinding.root)

        val exerciseFragment = ExerciseFragment()
        val nutriFragment = NutriFragment()
        val userinfoFragment = UserInfoFragment()
        val workoutFragment = WorkoutFragment()
        val profileFragment = ProfileFragment()

        setCurrentFragment(exerciseFragment)

        activityMainBinding.navView.setOnItemSelectedListener {
            when (it.itemId){
                R.id.exercise ->setCurrentFragment(exerciseFragment)
                R.id.nutri  -> setCurrentFragment(nutriFragment)
                R.id.userinfo  ->setCurrentFragment(userinfoFragment)
                R.id.workout  ->setCurrentFragment(workoutFragment)
                R.id.profile  ->setCurrentFragment(profileFragment)
            }
            true
        }
    }
    private fun setCurrentFragment(fragment:Fragment){
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.frame_layout, fragment)
            commit()
        }
    }
}