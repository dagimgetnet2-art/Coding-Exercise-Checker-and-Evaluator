public class PlagiarismDetector {
    public void checkPlagiarism(Submission[] sub){
        for (int i = 0; i < sub.length; i++) {
            for (int j = i + 1; j < sub.length; j++) {
                if(sub[i]!=null){
                if (sub[i].getCode().equals(sub[j].getCode())) {
                    sub[i].setPlagiarized(true);
                    sub[i].setPlagiarized(true);
                }
                    }
            }
        }
    }
}
