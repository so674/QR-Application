package org.example;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import java.io.IOException;
import java.nio.file.Paths;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) throws WriterException, IOException {
//        System.out.print("hello world");
        int width , heigth ;
        String data = "https://www.linkedin.com/in/sourin-mukherjee-503216318?utm_source=share_via&utm_content=profile&utm_medium=member_android";
        String path = "C:\\Users\\souri\\OneDrive\\Desktop\\Sourin_QR.jpg";
        // BitMatrix --> This class help us to create the qr code..
        BitMatrix matrix = new MultiFormatWriter().encode(data , BarcodeFormat.QR_CODE , width = 500 , heigth = 500);
        MatrixToImageWriter.writeToPath(matrix,  "jpg", Paths.get(path));
        System.out.println("Create Qr code successfully");

    }
}