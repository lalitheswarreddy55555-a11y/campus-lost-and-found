package lostfound.model;

public interface Reportable {
    String toReportLine();
    String[] toReportColumns();
}