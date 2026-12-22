package common;

public class Common {
	
	//게시판별 페이지 관리를 위한 내부클래스
	public static class Visit{
		//한 페이지에 보여줄 게시글 수 Common.Visit.BLOCKLIST
		public final static int BLOCKLIST = 3;
		
		//페이지 메뉴의 수( < 1 2 3 > )
		public final static int BLOCKPAGE = 3;
	}
	
	public static class Notice{
		//Common.Notice.BLOCKLIST
		public final static int BLOCKLIST = 5;
	}

}
