package com.example.statsapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.data.RadarData;
import com.github.mikephil.charting.data.RadarDataSet;
import com.github.mikephil.charting.data.RadarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    BarChart barChart;
    PieChart pieChart;
    RadarChart radarChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        barChart = findViewById(R.id.barChart);
        pieChart = findViewById(R.id.pieChart);
        radarChart = findViewById(R.id.radarChart);

        setupBarChart();
        setupPieChart();
        setupRadarChart();
    }

    private void setupBarChart() {
        ArrayList<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 85));
        entries.add(new BarEntry(1, 75));
        entries.add(new BarEntry(2, 90));
        entries.add(new BarEntry(3, 80));

        BarDataSet dataSet = new BarDataSet(entries, "Marks in Subjects");
        dataSet.setColors(ColorTemplate.MATERIAL_COLORS);

        BarData data = new BarData(dataSet);

        String[] labels = {"OOP", "DSU", "JPR", "MAD"};
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);

        barChart.setData(data);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    private void setupPieChart() {
        ArrayList<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(85, "HOMEWORK"));
        entries.add(new PieEntry(75, "CLASSWORK"));
        entries.add(new PieEntry(90, "ATTENDANCE"));
        entries.add(new PieEntry(80, "PLAY GROUND"));

        PieDataSet dataSet = new PieDataSet(entries, "Subject Share");
        dataSet.setColors(ColorTemplate.COLORFUL_COLORS);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.animateY(1000);
        pieChart.invalidate();
    }

    private void setupRadarChart() {
        ArrayList<RadarEntry> entries = new ArrayList<>();
        entries.add(new RadarEntry(85));
        entries.add(new RadarEntry(75));
        entries.add(new RadarEntry(90));
        entries.add(new RadarEntry(80));

        RadarDataSet dataSet = new RadarDataSet(entries, "Subject Radar");
        dataSet.setColors(ColorTemplate.VORDIPLOM_COLORS);
        dataSet.setFillColor(ColorTemplate.getHoloBlue());
        dataSet.setDrawFilled(true);

        RadarData data = new RadarData(dataSet);

        radarChart.setData(data);
        radarChart.getXAxis().setValueFormatter(new IndexAxisValueFormatter(new String[]{"OOP", "DSU", "JPR", "MAD"}));
        radarChart.animateY(1000);
        radarChart.invalidate();
    }
}
