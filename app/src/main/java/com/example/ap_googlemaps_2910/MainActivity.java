package com.example.ap_googlemaps_2910;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    //este es el mapa a utilizar
    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //cargar el fragmento del mapa
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager(). findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap)
    {
        myMap = googleMap;
        LatLng santaCruz = new LatLng(-17.78370397814883, -63.18095209687595);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruz, 100));

        //coordenadas del poligono
        LatLng punto1 = new LatLng(-17.81313953027641, -63.21242786877541);
        LatLng punto2 = new LatLng(-17.754685845877212, -63.21166521312974);
        LatLng punto3 = new LatLng(-17.756154393430975, -63.15193583811369);
        LatLng punto4 = new LatLng(-17.815345428081848, -63.15334792132842);

        //dibujar el poligono
        PolygonOptions polygonOptions = new PolygonOptions()
                .add(punto1, punto2, punto3, punto4)
                .strokeColor(0xFFFF0000)
                .fillColor(0x44F0000)
                .strokeWidth(5);
        myMap.addPolygon(polygonOptions);

        //agregar marcadores en cada vertice
        agregarMarcador(punto1, "Ubicacion 1");
        agregarMarcador(punto2, "Ubicacion 2");
        agregarMarcador(punto3, "Ubicacion 3");
        agregarMarcador(punto4, "Ubicacion 4");
    }

    private void agregarMarcador(LatLng posicion, String titulo)
    {
        myMap.addMarker(new MarkerOptions()
                .position(posicion)
                .title(titulo)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
    }
}