import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        String[] nama = { "Adi", "Budi", "Cahyo", "Diana", "Eva" };
        String[] hasil = cariNamaTerpanjang(nama);

        if (hasil.length == 0) {
            System.out.println("Tidak ada nama pada array.");
        } else {
            System.out.print("Nama terpanjang adalah: ");
            for (String s : hasil)
                System.out.print(s + " ");
        }
    }

    public static String[] cariNamaTerpanjang(String[] array) {
        if (array == null || array.length == 0)
            return new String[0];

        List<String> hasil = new ArrayList<>();
        int maxLen = 0;

        for (String item : array) {
            if (item == null)
                continue;

            int len = item.trim().replaceAll("\\s+", "").length();

            if (len > maxLen) {
                hasil.clear();
                hasil.add(item);
                maxLen = len;
            } else if (len == maxLen) {
                hasil.add(item);
            }
        }

        return hasil.toArray(new String[0]);
    }
}
