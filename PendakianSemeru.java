import java.util.Scanner;

public class PendakianSemeru {
    public static void main(String[] args) {
        // Representasi Peta Grid 6x12:
        // 'S' = Start (P1 - Pos Ranu Pane)
        // 'F' = Finish (Puncak Mahameru)
        // 'P' = Pos / Area Istirahat (P2, P3, P4, P5, RK, TC)
        // 'G' = Jalur Hijau (Aman)
        // 'X' = Jurang / Blank (Merah)
        char[][] peta = {
            {'F', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'G', 'G', 'G', 'G'},
            {'G', 'X', 'G', 'G', 'G', 'X', 'X', 'P', 'X', 'G', 'X', 'G'},
            {'G', 'X', 'X', 'X', 'G', 'P', 'G', 'G', 'G', 'G', 'X', 'G'},
            {'G', 'P', 'G', 'G', 'G', 'X', 'G', 'G', 'X', 'X', 'X', 'G'},
            {'G', 'G', 'X', 'G', 'G', 'X', 'P', 'X', 'X', 'X', 'X', 'G'},
            {'P', 'G', 'X', 'P', 'G', 'X', 'G', 'G', 'G', 'G', 'G', 'S'}
        };

        Scanner input = new Scanner(System.in);
        
        // Meminta input dari user
        System.out.print("Tenaga : ");
        int tenaga = input.nextInt();
        System.out.print("Jalur : ");
        String jalur = input.next();

        // Posisi awal berada di P1 (baris ke-6, kolom ke-12 pada array)
        int baris = 6; 
        int kolom = 12; 
        boolean gagal = false;

        // Mengeksekusi setiap langkah dalam string jalur
        for (int i = 0; i < jalur.length(); i++) {
            char langkah = jalur.charAt(i);

            // Jika karakter adalah 'r' (istirahat), perhatikan case-sensitivenya
            if (langkah == 'r') {
                // Cek apakah posisi saat ini adalah Pos (S, P, atau F)
                if (peta[baris][kolom] == 'P' || peta[baris][kolom] == 'S' || peta[baris][kolom] == 'F') {
                    tenaga += 10;
                } else {
                    System.out.println("Mohon maaf, istirahat hanya diperbolehkan di Pos -pos yang tersedia");
                    gagal = true;
                    break; // Hentikan pendakian
                }
            } else {
                // Eksekusi pergerakan arah
                if (langkah == 'L') kolom--;
                else if (langkah == 'R') kolom++;
                else if (langkah == 'U') baris--;
                else if (langkah == 'D') baris++;

                // Setiap pergerakan (selain istirahat) mengurangi 1 tenaga
                tenaga--; 

                // 1. Pengecekan tenaga
                if (tenaga < 0) {
                    System.out.println("Jalur anda benar, tapi tenaga anda tidak akan kuat, coba jalur lain atau sempatkan istirahat terlebih dahulu");
                    gagal = true;
                    break;
                }

                // 2. Pengecekan batas peta dan area merah (jurang/X)
                if (baris < 0 || baris >= 6 || kolom < 0 || kolom >= 12 || peta[baris][kolom] == 'X') {
                    System.out.println("Jalur anda salah, anda masuk ke jurang/blank 45");
                    gagal = true;
                    break;
                }
            }
        }

        // Jika tidak ada error atau kegagalan di tengah jalan, periksa posisi akhir
        if (!gagal) {
            if (peta[baris][kolom] == 'F') {
                System.out.println("Selamat Pendakian anda berhasil mencapai Puncak Mahameru, sisa tenaga anda " + tenaga);
            } else {
                System.out.println("Pendakian berhenti, namun Anda belum mencapai Puncak Mahameru. Sisa tenaga: " + tenaga);
            }
        }
        
        input.close();
    }
}
