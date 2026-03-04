package com.jujulioed;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Utils {

    public static String getFileData(String path) {
        File file = new File(path);
        StringBuilder stringData = new StringBuilder();
        try (Scanner data = new Scanner(file);){
            while (data.hasNextLine()) {
                stringData.append(data.nextLine());
            }
        } catch (Exception e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        return stringData.toString();
    }
}
