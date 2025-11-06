package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 5;
		int fix = 0;
		int wartend = 4;
		boolean istVoll = true;
		
		if(fix<max && wartend > 0) {
			int freie = max-fix;
			
			if(wartend >= freie) {
			fix = fix + freie;
			wartend = wartend - freie;
			istVoll = true;
			} else {
				fix = fix + wartend;
				wartend = 0;
				istVoll = false;
			}
		}
		if(fix<max) {
			istVoll = false;
		} else {
			istVoll = true;
		}
		
	}
}
