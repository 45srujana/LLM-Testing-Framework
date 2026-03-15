package utils;

import models.PromptResult;

import java.io.FileWriter;
import java.util.List;

public class ReportGenerator {

    public static void generate(List<PromptResult> results) {

        try {

            FileWriter writer = new FileWriter("reports/result-report.html");

            writer.write("<html>");
            writer.write("<head>");
            writer.write("<title>LLM Testing Report</title>");

            writer.write("<style>");
            writer.write("body { font-family: Arial; }");
            writer.write("table { border-collapse: collapse; width: 80%; margin:auto; }");
            writer.write("th, td { border:1px solid black; padding:10px; text-align:center; }");
            writer.write("th { background-color:#333; color:white; }");
            writer.write(".pass { background-color:#4CAF50; color:white; }");
            writer.write(".fail { background-color:#f44336; color:white; }");
            writer.write("</style>");

            writer.write("</head>");
            writer.write("<body>");

            writer.write("<h2 style='text-align:center'>LLM Model Comparison Report</h2>");

            writer.write("<table>");

            writer.write("<tr>");
            writer.write("<th>Prompt</th>");
            writer.write("<th>ChatGPT Result</th>");
            writer.write("<th>Claude Result</th>");
            writer.write("</tr>");

            for (PromptResult r : results) {

                writer.write("<tr>");

                writer.write("<td>" + r.prompt + "</td>");

                String chatgptStatus = r.chatgptResult ? "PASS" : "FAIL";
                String chatgptClass = r.chatgptResult ? "pass" : "fail";

                writer.write("<td class='" + chatgptClass + "'>" + chatgptStatus + "</td>");

                String claudeStatus = r.claudeResult ? "PASS" : "FAIL";
                String claudeClass = r.claudeResult ? "pass" : "fail";

                writer.write("<td class='" + claudeClass + "'>" + claudeStatus + "</td>");

                writer.write("</tr>");
            }

            writer.write("</table>");
            writer.write("</body>");
            writer.write("</html>");

            writer.close();

            System.out.println("HTML report generated successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}