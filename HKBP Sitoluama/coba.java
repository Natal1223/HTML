// NIM-Nama

public class E04 {

    public static void main(String[] args) {
        String[] titlelist = new String[10];
        String[] tasklist = new String[10];
        String[] kodematkul = new String[10];
        String[] datadosen = new String[10];
        String[] status = new String[10];
        double[] prioritas = new double[10];
        String[] deadline = new String[10];
        String[] keterangan = new String[10];
        String[] deskripsi = new String[10];

        addtask(titlelist, tasklist, kodematkul, datadosen, status, prioritas, deadline, keterangan, deskripsi);
        updatestatustask(titlelist, tasklist, kodematkul, datadosen, status, prioritas, deadline, keterangan, deskripsi);
        showassignment(titlelist, tasklist, kodematkul, datadosen, status, prioritas, deadline, keterangan, deskripsi);
    }
    
    public static void addtask(String[] titlelist, String[] tasklist, String[] kodematkul, String[] datadosen, String[] status, double[] prioritas, String[] deadline, String[] keterangan, String[] deskripsi) {
        int i, j, k, swap;

        for (i = 0; i <= 9; i++) {
            System.out.println("Masukkan Judul Tugas: ");
            titlelist[i] = input.nextLine();
            System.out.println("Masukkan Kode Mata Kuliah: ");
            kodematkul[i] = input.nextLine();
            System.out.println("Masukkan Mata Kuliah: ");
            tasklist[i] = input.nextLine();
            System.out.println("Masukkan Data Dosen: ");
            datadosen[i] = input.nextLine();
            System.out.println("Masukkan Deadline: ");
            deadline[i] = input.nextLine();
            System.out.println("Masukkan Deskripsi: ");
            deskripsi[i] = input.nextLine();
            System.out.println("Masukkan Status: ");
            status[i] = input.nextLine();
            System.out.println("Masukkan Prioritas: ");
            prioritas[i] = input.nextDouble();
            if (prioritas[i] == 1.0) {
                keterangan[i] = "Tugas ini relatif ringan, tapi jangan tunda terlalu lama";
            } else {
                if (prioritas[i] == 2.0) {
                    keterangan[i] = "Tugas ini memiliki prioritas menengah";
                } else {
                    if (prioritas[i] == 3.0) {
                        keterangan[i] = "Selesai";
                    } else {
                        keterangan[i] = "Tidak diketahui";
                    }
                }
            }
        }
    }
    
    public static void showassignment(String[] tasklist, String[] kodematkul, String[] datadosen, String[] status, double[] prioritas, String[] deadline, String[] keterangan, String[] deskripsi, String[] titlelist) {
        int i, j, k, swap;

        for (i = 0; i <= 9; i++) {
            for (j = 0; j <= 8; j++) {
                for (k = j + 1; k <= 9; k++) {
                    if (prioritas[j] < prioritas[k]) {
                        swap = (int) prioritas[j];
                        prioritas[j] = prioritas[k];
                        prioritas[k] = swap;
                    }
                }
            }
            System.out.println("Prioritas: " + prioritas[i]);
            System.out.println(titlelist[i] + "|" + kodematkul[i] + "|" + tasklist[i] + "|" + datadosen[i] + "|" + deadline[i] + "|" + deskripsi[i] + "|" + status + "|" + keterangan[i]);
        }
    }
    
    public static void updatestatustask(String[] tasklist, String[] kodematkul, String[] status, double[] prioritas, String[] deadline, String[] keterangan, String[] deskripsi) {
        int i;
        String findmatkul, newstatus;

        System.out.println("Masukkan Kode Mata Kuliah yang ingin diupdate: ");
        findmatkul = input.nextLine();
        for (i = 0; i <= 9; i++) {
            if (kodematkul[i].equals(findmatkul)) {
                System.out.println("Masukkan Status Baru: ");
                newstatus = input.nextLine();
                status[i] = newstatus;
            }
        }
    }
}