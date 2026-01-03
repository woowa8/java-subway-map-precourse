package subway.view;

import subway.domain.Line;
import subway.domain.Station;

import java.util.Scanner;
import java.util.function.Supplier;

public class InputView {
    private final Scanner sc;

    public InputView(Scanner scanner){
        this.sc = scanner;
    }

    public String choose(){
        return retryOnError(() -> {
            System.out.println("## 원하는 기능을 선택하세요.");
            String choice = sc.nextLine();
            System.out.println();

            if(!choice.matches("[1-4]") && !choice.matches("[Q|B]")){
                throw new IllegalArgumentException("[ERROR] 선택할 수 없는 기능입니다.");
            }

            return choice;
        });
    }

    // 1. 역 기능
    public Station registrationStation(){
        return retryOnError(() -> {
            System.out.println("## 등록할 역 이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return new Station(name);
        });
    }

    public String deleteStation(){
        return retryOnError(() -> {
            System.out.println("## 삭제할 역 이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    // 2. 노선 기능
    public Line registrationLine(){
        return retryOnError(() -> {
            System.out.println("## 등록할 노선 이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return new Line(name);
        });
    }

    public String registrationStartAndEndLineName(String target){    // 상행인지 하행인지 명시
        return retryOnError(() -> {
            System.out.println("## 등록할 노선의 " + target + " 종점역 이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    public String deleteLine(){
        return retryOnError(() -> {
            System.out.println("## 삭제할 노선 이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    // 3. 구간 기능
    public String registrationGapInputLine(){
        return retryOnError(() -> {
            System.out.println("## 노선을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    public String registrationGapInputStations(){
        return retryOnError(() -> {
            System.out.println("## 역이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    public int registrationGapInputInd(){
        return retryOnError(() -> {
            System.out.println("## 순서를 입력하세요.");
            Scanner sc = new Scanner(System.in);
            int order = Integer.parseInt(sc.nextLine());
            System.out.println();

            return order;
        });
    }

    public String deleteGapLine(){
        return retryOnError(() -> {
            System.out.println("## 삭제할 구간의 노선 이름을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    public String deleteGapStations(){
        return retryOnError(() -> {
            System.out.println("## 삭제할 구간의 역을 입력하세요.");
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            System.out.println();

            return name;
        });
    }

    private <T> T retryOnError(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
