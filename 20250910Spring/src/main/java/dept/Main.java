package dept;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // 스프링 컨텍스트 로드
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(AppCtx.class);

        // DeptDao 빈 꺼내오기
        DeptDao dao = ctx.getBean(DeptDao.class);

        // 1) 전체 건수 출력
        System.out.println("총 건수: " + dao.count());

        // 2) 데이터 입력 (필요할 때만 주석 해제)
        // dao.insert(new Member("10", "ACCOUNTING", "SEOUL"));
        // dao.insert(new Member("20", "RESEARCH", "BUSAN"));
        // System.out.println("입력 완료!");

        // 3) 특정 loc로 조회
        Member one = dao.selectByLocal("BOSTON");
        System.out.println("LOCAL 조회: " + one);

        // 4) 전체 조회
        System.out.println("=== 전체 목록 ===");
        for (Member member : dao.selectAll()) {
            System.out.println(member);
        }

        ctx.close();
    }
}
