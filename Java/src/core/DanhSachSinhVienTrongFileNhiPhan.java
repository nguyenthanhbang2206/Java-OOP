package core;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class DanhSachSinhVienTrongFileNhiPhan {

    private static class SinhVien implements Serializable {
        private String ma, ten, lop;
        private Date ngaysinh;
        private float gpa;

        @Override
        public String toString() {
            SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
            return String.format("%s %s %s %s %.2f",
                    ma, ten, lop, f.format(ngaysinh), gpa);
        }
    }

    public static void main(String[] args) {
        try {
            ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream("SV.in"));

            ArrayList<SinhVien> list = (ArrayList<SinhVien>) ois.readObject();

            for (SinhVien sv : list) {
                System.out.println(sv);
            }

            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
