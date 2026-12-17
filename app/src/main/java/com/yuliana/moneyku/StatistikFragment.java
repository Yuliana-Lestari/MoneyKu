package com.yuliana.moneyku;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class StatistikFragment extends Fragment {

    public StatistikFragment() {
        // Konstruktor kosong
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_statistik, container, false);

        // Grafik pemasukan dan pengeluaran
        BarChart barChart = view.findViewById(R.id.barChart);

        ArrayList<BarEntry> pemasukan = new ArrayList<>();
        pemasukan.add(new BarEntry(0, 5));
        pemasukan.add(new BarEntry(1, 6));
        pemasukan.add(new BarEntry(2, 7));

        ArrayList<BarEntry> pengeluaran = new ArrayList<>();
        pengeluaran.add(new BarEntry(0, 2));
        pengeluaran.add(new BarEntry(1, 3));
        pengeluaran.add(new BarEntry(2, 2));

        BarDataSet dataPemasukan =
                new BarDataSet(pemasukan, "Pemasukan");

        dataPemasukan.setColor(0xFF4CAF50);

        BarDataSet dataPengeluaran =
                new BarDataSet(pengeluaran, "Pengeluaran");

        dataPengeluaran.setColor(0xFFE57373);

        BarData barData = new BarData(
                dataPemasukan, dataPengeluaran);

        barData.setBarWidth(0.35f);

        barChart.setData(barData);

        barChart.getDescription().setEnabled(false);
        barChart.getAxisRight().setEnabled(false);

        barChart.getXAxis().setValueFormatter(
                new IndexAxisValueFormatter(
                        new String[]{"Oktober", "November", "Desember"}));

        barChart.getXAxis().setGranularity(1f);
        barChart.getXAxis().setAxisMinimum(-0.5f);
        barChart.getXAxis().setAxisMaximum(2.5f);

        barChart.groupBars(-0.35f, 0.1f, 0.05f);

        barChart.animateY(1000);
        barChart.invalidate();

        // Diagram lingkaran pengeluaran
        PieChart pieChart = view.findViewById(R.id.pieChart);

        ArrayList<PieEntry> kategori = new ArrayList<>();
        kategori.add(new PieEntry(40, "Makanan"));
        kategori.add(new PieEntry(25, "Transportasi"));
        kategori.add(new PieEntry(20, "Belanja"));
        kategori.add(new PieEntry(15, "Tagihan"));

        PieDataSet pieDataSet =
                new PieDataSet(kategori, "Kategori Pengeluaran");

        pieDataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        pieDataSet.setValueTextSize(12f);

        PieData pieData = new PieData(pieDataSet);

        pieChart.setData(pieData);
        pieChart.setUsePercentValues(true);
        pieChart.getDescription().setEnabled(false);
        pieChart.setCenterText("Pengeluaran");
        pieChart.setCenterTextSize(15f);

        pieChart.animateY(1000);
        pieChart.invalidate();

        return view;
    }
}
