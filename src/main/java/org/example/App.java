package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    private Scanner sc;
    private List<WiseSaying> wiseSayings;
    private int wiseSayingNum;

    public App() {
        sc = new Scanner(System.in);
        wiseSayings = new ArrayList<>();
        wiseSayingNum = 0;
    }

    public void run() {
        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String input = sc.nextLine();

            if (input.equals("종료")) {
                System.out.println("종료");
                break;
            } else if (input.equals("등록")) {
                actionWrite();
            } else if (input.equals("목록")) {
                actionList();
            } else if (input.equals("삭제")) {
                actionDelete();
            } else if (input.equals("수정")) {
                actionModify();
            }
        }
    }

    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");
        wiseSayings.forEach(ws ->
                System.out.println(ws.getId() + " / " + ws.getAuthor() + " / " + ws.getText())
        );
    }

    private void actionWrite() {

        System.out.print("명언:");
        String text = sc.nextLine();

        if (text.equals("0")) {
            System.out.println("등록을 취소했습니다.");
            return;
        }

        System.out.print("작가: ");
        String author = sc.nextLine();

        wiseSayingNum++;

        WiseSaying ws = new WiseSaying(wiseSayingNum, text, author);

        wiseSayings.add(ws);
        System.out.println(ws.getId() + "번 명언이 등록되었습니다");
    }

    private void actionDelete() {
        while (true) {
            System.out.println("몇번 명언을 삭제하시겠습니까? ( 취소 : 0 )");
            int deleteTarget = Integer.parseInt(sc.nextLine());

            if (deleteTarget == 0) {
                System.out.println("삭제를 취소했습니다.");
                return;
            }

            boolean deleted = delete(deleteTarget);
            if (deleted) {
                System.out.println(deleteTarget + "번 명언이 삭제되었습니다.");
                break;
            } else {
                System.out.println("해당 번호의 명언이 존재하지 않습니다.");
            }
        }
    }

    private boolean delete(int deleteTarget) {
        for (int i = 0; i < wiseSayings.size(); i++) {
            if (wiseSayings.get(i).getId() == deleteTarget) {
                wiseSayings.remove(i);
                return true;
            }
        }
        return false;
    }

    private void actionModify() {
        System.out.println("몇번 명언을 수정하시겠습니까? (취소: 0)");
        int modifyTarget = Integer.parseInt(sc.nextLine());

        if (modifyTarget == 0) {
            System.out.println("수정을 취소했습니다.");
            return;
        }

        System.out.print("새 명언: ");
        String newText = sc.nextLine();
        System.out.print("새 작가: ");
        String newAuthor = sc.nextLine();

        if (newText.equals("0") || newAuthor.equals("0")) {
            System.out.println("수정을 취소했습니다.");
            return;
        }

        boolean modified = modifyWiseSaying(modifyTarget, newText, newAuthor);

        if (modified) {
            System.out.println(modifyTarget + "번 명언이 수정되었습니다.");
        } else {
            System.out.println("해당 번호의 명언이 존재하지 않습니다롱.");
        }
    }

    private boolean modifyWiseSaying(int id, String newText, String newAuthor) {
        for (WiseSaying ws : wiseSayings) {
            if (ws.getId() == id) {
                ws.setText(newText);
                ws.setAuthor(newAuthor);
                return true;
            }
        }
        return false;
    }
}

