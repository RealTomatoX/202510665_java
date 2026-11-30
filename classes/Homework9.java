import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Homework9 {
    public static void main(String[] args) {
        Map<String, String> accounts = new HashMap<>();

        try (Scanner fileScanner = new Scanner(new File("db.txt"))) {
            while (fileScanner.hasNext()) {
                String id = fileScanner.next();
                String password = fileScanner.next();
                accounts.put(id, password);
            }
        } catch (FileNotFoundException e) {
            System.out.println("db.txt 파일을 찾을 수 없습니다.");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("id와 password를 입력해주세요.");
                System.out.print("id : ");
                if (!scanner.hasNextLine()) {
                    break;
                }

                String id = scanner.nextLine().trim();
                if (!accounts.containsKey(id)) {
                    System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
                    System.out.println();
                    continue;
                }

                System.out.print("password : ");
                if (!scanner.hasNextLine()) {
                    break;
                }

                String password = scanner.nextLine().trim();
                if (accounts.get(id).equals(password)) {
                    System.out.println("id와 비밀번호가 일치합니다.");
                    break;
                }

                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
                System.out.println();
            }
        }
    }
}
