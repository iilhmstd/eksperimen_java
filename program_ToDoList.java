import java.util.Scanner;
public class program_ToDoList {
    public static void main( String[] args) {
        Scanner input = new Scanner(System.in);
        
        String list_data[][] = new String[10][2];
        int pilihan;
        
        do {
        System.out.println("=====================================");
        System.out.println("========= Program to-do-list ========");
        System.out.println("=====================================");
        System.out.println();
        
        System.out.println("|||||||||||||| MENU |||||||||||||||||");
        System.out.println("1. Tambah Tugas");
        System.out.println("2. Lihat List tugas");
        System.out.println("3. Hapus tugas");
        System.out.println("4. Tandai tugas yang sudah selesai");
        System.out.println("5. Keluar Program");
        System.out.print("Pilih Menu: ");
        pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                    System.out.println("Masukkan jumlah tugas yanng ingin diinput: ");
                    int Jdata = input.nextInt();
                    
                    for (int b=0;b<=Jdata;b++) {
                        for (int k=0;k<3;k++) {
                            System.out.print("masukkan tugas ke- " + (b+1) + ": ");
                            list_data[b][0] = input.nextLine();
                            System.out.print("Deadline tugas : ");
                            list_data[b][1] = input.nextLine();
                            System.out.println("Status : ");
                            list_data[b][2] = input.nextLine();
                            
                        }
                    }

                    break;
            case 2: 

                    break;
            case 3: 

                    break;
            case 4: 

                    break;
            case 5: 
                    System.out.println("Program selesai....");
                    System.exit(0);
                    break;
            default:
                System.out.println("Eror: pilihan tidak valid");
        }
        System.out.println();
        } while (pilihan != 5); {
            
        }

    
    }    
}
