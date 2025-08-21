import java.util.Scanner;

public class bai13_switchcasejava_btvn {
    //2. Switch case bien the
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Moi bam so de chon: ");
            int t = sc.nextInt();
            switch (t) {
                case 1:
                    System.out.println("Tim theo ten");
                    break;
                case 2:
                    System.out.println("Tim theo tac gia");
                    break;
                case 3:
                    System.out.println("Tim theo nha xuat ban");
                    break;
                case 4:
                    System.out.println("Tim theo tieu de");
                    break;
                default:
                    System.out.println("Phim bam khong hop le");
                    break;

            }
        }
    }
