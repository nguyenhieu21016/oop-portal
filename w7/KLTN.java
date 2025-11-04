public class KLTN<T, V> {
    private T student;
    private V supervisor;
    private String thesisTitle;

    public KLTN() {
    }

    public KLTN(T student, V supervisor, String thesisTitle) {
        this.student = student;
        this.supervisor = supervisor;
        this.thesisTitle = thesisTitle;
    }

    public T getStudent() {
        return student;
    }

    public void setStudent(T student) {
        this.student = student;
    }

    public V getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(V supervisor) {
        this.supervisor = supervisor;
    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }

    @Override
    public String toString() {
        return "KLTN{" +
                "student=" + student +
                ", supervisor=" + supervisor +
                ", thesisTitle='" + thesisTitle + '\'' +
                '}';
    }
}

