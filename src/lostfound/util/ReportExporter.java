package lostfound.util;

import lostfound.model.Reportable;
import java.io.*;
import java.util.List;

public class ReportExporter {
    public static void exportText(File file, String title, List<? extends Reportable> items) throws IOException {
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            out.println(title);
            out.println("=".repeat(title.length()));
            for (Reportable r : items) out.println(r.toReportLine());
        }
    }

    public static void exportCsv(File file, List<? extends Reportable> items) throws IOException {
        try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            if (!items.isEmpty()) out.println(String.join(",", items.get(0).toReportColumns()));
            for (Reportable r : items) out.println(String.join(",", r.toReportColumns()));
        }
    }
}