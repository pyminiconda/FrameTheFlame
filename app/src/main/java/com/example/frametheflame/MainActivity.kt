package com.example.frametheflame

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

/**
 * MainActivity demonstrating extensive FrameLayout usage
 *
 * This app showcases:
 * - Multiple child views in FrameLayout with z-ordering
 * - Dynamic view visibility management
 * - Gravity positioning within FrameLayout
 * - Layer management and overlay techniques
 * - Practical use of FrameLayout for image editing UI
 */
class MainActivity : AppCompatActivity() {

    // FrameLayout references - demonstrating nested FrameLayouts
    private lateinit var mainFrame: FrameLayout
    private lateinit var imageFrame: FrameLayout

    // Layer views
    private lateinit var baseImageView: ImageView
    private lateinit var filterOverlay: View
    private lateinit var textOverlay: TextView
    private lateinit var frameOverlay: ImageView
    private lateinit var loadingOverlay: FrameLayout

    // Control buttons
    private lateinit var btnToggleFilter: Button
    private lateinit var btnToggleText: Button
    private lateinit var btnToggleFrame: Button
    private lateinit var btnToggleLoading: Button
    private lateinit var btnChangeGravity: Button

    // State variables
    private var currentGravityIndex = 0
    private val gravityOptions = arrayOf(
        Gravity.CENTER,
        Gravity.TOP or Gravity.START,
        Gravity.TOP or Gravity.END,
        Gravity.BOTTOM or Gravity.START,
        Gravity.BOTTOM or Gravity.END
    )
    private val gravityNames = arrayOf(
        "Center",
        "Top Left",
        "Top Right",
        "Bottom Left",
        "Bottom Right"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupClickListeners()
        demonstrateFrameLayoutFeatures()
    }

    /**
     * Initialize all views from layout
     * Demonstrates finding nested FrameLayout components
     */
    private fun initializeViews() {
        // Main FrameLayout container
        mainFrame = findViewById(R.id.mainFrame)
        imageFrame = findViewById(R.id.imageFrame)

        // Layer views within FrameLayout
        baseImageView = findViewById(R.id.baseImageView)
        filterOverlay = findViewById(R.id.filterOverlay)
        textOverlay = findViewById(R.id.textOverlay)
        frameOverlay = findViewById(R.id.frameOverlay)
        loadingOverlay = findViewById(R.id.loadingOverlay)

        // Control buttons
        btnToggleFilter = findViewById(R.id.btnToggleFilter)
        btnToggleText = findViewById(R.id.btnToggleText)
        btnToggleFrame = findViewById(R.id.btnToggleFrame)
        btnToggleLoading = findViewById(R.id.btnToggleLoading)
        btnChangeGravity = findViewById(R.id.btnChangeGravity)
    }

    /**
     * Setup click listeners for interactive layer control
     * Demonstrates dynamic visibility management in FrameLayout
     */
    private fun setupClickListeners() {
        // Toggle filter overlay - demonstrates View.VISIBLE and View.GONE
        btnToggleFilter.setOnClickListener {
            filterOverlay.visibility = if (filterOverlay.visibility == View.VISIBLE) {
                btnToggleFilter.text = "Show Filter"
                View.GONE
            } else {
                btnToggleFilter.text = "Hide Filter"
                View.VISIBLE
            }
        }

        // Toggle text overlay
        btnToggleText.setOnClickListener {
            textOverlay.visibility = if (textOverlay.visibility == View.VISIBLE) {
                btnToggleText.text = "Show Text"
                View.GONE
            } else {
                btnToggleText.text = "Hide Text"
                View.VISIBLE
            }
        }

        // Toggle frame overlay
        btnToggleFrame.setOnClickListener {
            frameOverlay.visibility = if (frameOverlay.visibility == View.VISIBLE) {
                btnToggleFrame.text = "Show Frame"
                View.GONE
            } else {
                btnToggleFrame.text = "Hide Frame"
                View.VISIBLE
            }
        }

        // Toggle loading overlay - demonstrates overlay pattern
        btnToggleLoading.setOnClickListener {
            loadingOverlay.visibility = if (loadingOverlay.visibility == View.VISIBLE) {
                btnToggleLoading.text = "Show Loading"
                View.GONE
            } else {
                btnToggleLoading.text = "Hide Loading"
                View.VISIBLE
            }
        }

        // Change text gravity - demonstrates layout_gravity changes
        btnChangeGravity.setOnClickListener {
            currentGravityIndex = (currentGravityIndex + 1) % gravityOptions.size
            val params = textOverlay.layoutParams as FrameLayout.LayoutParams
            params.gravity = gravityOptions[currentGravityIndex]
            textOverlay.layoutParams = params

            btnChangeGravity.text = "Gravity: ${gravityNames[currentGravityIndex]}"
        }
    }

    /**
     * Demonstrates key FrameLayout features programmatically
     * Shows how to manipulate z-order and add views dynamically
     */
    private fun demonstrateFrameLayoutFeatures() {
        // Set initial states
        filterOverlay.visibility = View.GONE
        loadingOverlay.visibility = View.GONE

        // Demonstrate z-ordering by bringing loading overlay to front
        // In FrameLayout, children are drawn in order they're added
        // Later children appear on top
        loadingOverlay.bringToFront()

        // Add dynamic view to demonstrate programmatic FrameLayout usage
        addWatermarkDynamically()
    }

    /**
     * Demonstrates adding views programmatically to FrameLayout
     * Shows proper use of FrameLayout.LayoutParams with gravity
     */
    private fun addWatermarkDynamically() {
        val watermark = TextView(this).apply {
            text = "FrameLayout Demo"
            textSize = 12f
            setTextColor(ContextCompat.getColor(context, android.R.color.white))
            alpha = 0.5f
            setPadding(16, 16, 16, 16)
        }

        // Create LayoutParams with gravity for positioning
        val params = FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            gravity = Gravity.BOTTOM or Gravity.END
            setMargins(0, 0, 16, 16)
        }

        // Add to imageFrame (nested FrameLayout)
        imageFrame.addView(watermark, params)
    }

    /**
     * Demonstrates removing views from FrameLayout
     * Can be called to clean up dynamic views
     */
    private fun removeWatermark() {
        // Find and remove the watermark if needed
        for (i in 0 until imageFrame.childCount) {
            val child = imageFrame.getChildAt(i)
            if (child is TextView && child.text == "FrameLayout Demo") {
                imageFrame.removeView(child)
                break
            }
        }
    }
}