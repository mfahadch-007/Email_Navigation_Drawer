package com.example.email_navigation_drawer

import android.os.Bundle
import android.view.Gravity
import android.widget.Toast
import androidx.activity.OnBackPressedDispatcher
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout
    lateinit var navigationView: NavigationView

    lateinit var toolbar: Toolbar
    lateinit var toogle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.navigationView)
        toolbar = findViewById(R.id.toolbar)

        setSupportActionBar(toolbar)

        toogle = ActionBarDrawerToggle(this@MainActivity, drawerLayout,toolbar, R.string.OpenDrawer
            ,R.string.CloseDrawer)

        drawerLayout.addDrawerListener(toogle)
        toogle.syncState()

        navigationView.setNavigationItemSelectedListener {
            val id: Int = it.itemId

            if (id == R.id.primaryEmail){

                loadFragment(PrimaryFragment())
                Toast.makeText(this@MainActivity, "You opened Primary Email", Toast.LENGTH_SHORT).show()

            }

            else if (id == R.id.socialEmail)
            {
                Toast.makeText(this@MainActivity,"You opened Social Email", Toast.LENGTH_SHORT).show()
            }

            else
            {
                Toast.makeText(this@MainActivity, "You opened Promotion Email", Toast.LENGTH_SHORT).show()
            }

            drawerLayout.closeDrawer(GravityCompat.START)

            return@setNavigationItemSelectedListener true

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawerLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun loadFragment(fragment: Fragment){
        val fragmentManager: FragmentManager = supportFragmentManager
        val fragmentTransaction: FragmentTransaction = fragmentManager.beginTransaction()

        fragmentTransaction.add(R.id.FrameContainer, fragment)
        fragmentTransaction.commit()

        Toast.makeText(this@MainActivity, "IT Called", Toast.LENGTH_SHORT).show()

    }
}