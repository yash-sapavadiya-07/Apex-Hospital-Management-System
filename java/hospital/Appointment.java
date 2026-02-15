package hospital;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private String date;

    public Appointment(int id, int patientId, int doctorId, String date) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Appointment [ID=" + id + ", Patient ID=" + patientId + ", Doctor ID=" + doctorId + ", Date=" + date + "]";
    }
}
