package com.example.myapplication111;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanIntentResult;
import com.journeyapps.barcodescanner.ScanOptions;

public class MainActivity extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_REQUEST_CODE = 100;
    private Button scanButton;

    private final com.journeyapps.barcodescanner.ScanContract scanContract = new ScanContract();
    private final androidx.activity.result.ActivityResultLauncher<ScanOptions> barcodeLauncher =
            registerForActivityResult(scanContract, this::onScanResult);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        scanButton = findViewById(R.id.scan_button);

        scanButton.setOnClickListener(v -> {
            checkCameraPermissionAndScan();
        });
    }

    private void checkCameraPermissionAndScan() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_REQUEST_CODE);
        } else {
            launchQRScanner();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                launchQRScanner();
            } else {
                Toast.makeText(this,
                        "Для сканирования QR-кода необходим доступ к камере",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void launchQRScanner() {
        ScanOptions options = new ScanOptions();
        options.setPrompt("Наведите камеру на QR-код");
        options.setBeepEnabled(true);
        options.setOrientationLocked(false);
        options.setDesiredBarcodeFormats(ScanOptions.QR_CODE);
        options.setCameraId(0);
        options.setBarcodeImageEnabled(true);
        barcodeLauncher.launch(options);
    }

    private void onScanResult(ScanIntentResult result) {
        if (result.getContents() != null) {
            String scannedText = result.getContents().trim().toLowerCase();


            if (scannedText.equals("дом") || scannedText.equals("house")) {
                openResultActivity("Дом", R.drawable.house);
            }
            else if (scannedText.equals("машина") || scannedText.equals("car")) {
                openResultActivity("Машина", R.drawable.car);
            }
            else if (scannedText.equals("корова") || scannedText.equals("cow")) {
                openResultActivity("Корова", R.drawable.cow);
            }
            else {
                Toast.makeText(this,
                        "Отсканировано: " + scannedText + "\nИзображения для этого текста нет",
                        Toast.LENGTH_LONG).show();
                launchQRScanner();
            }
        } else {
            Toast.makeText(this, "Сканирование отменено", Toast.LENGTH_SHORT).show();
        }
    }

    private void openResultActivity(String title, int imageResId ){
        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("TITLE", title);
        intent.putExtra("IMAGE_RES_ID", imageResId);
        startActivity(intent);
    }
}