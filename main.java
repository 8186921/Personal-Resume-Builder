import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    // Convert special characters to HTML-safe characters
    public static String escapeHTML(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Personal Resume Builder =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your skills: ");
        String skills = sc.nextLine();

        System.out.print("Enter your education: ");
        String education = sc.nextLine();

        System.out.print("Enter your project details: ");
        String project = sc.nextLine();

        try {
            FileWriter fw = new FileWriter("resume.html");

            fw.write("<!DOCTYPE html>");
            fw.write("<html>");
            fw.write("<head>");
            fw.write("<title>Personal Resume</title>");

            fw.write("<style>");
            fw.write("body { font-family: Arial; background: #f4f4f4; padding: 30px; }");
            fw.write(".resume { max-width: 700px; margin: auto; background: white; padding: 30px; border-radius: 10px; }");
            fw.write("h1 { color: #2c3e50; }");
            fw.write("h2 { color: #0077b6; border-bottom: 1px solid #ddd; padding-bottom: 5px; }");
            fw.write("p { line-height: 1.6; }");
            fw.write("</style>");

            fw.write("</head>");
            fw.write("<body>");

            fw.write("<div class='resume'>");

            fw.write("<h1>" + escapeHTML(name) + "</h1>");

            fw.write("<p>Email: " + escapeHTML(email) + "</p>");

            fw.write("<h2>Skills</h2>");
            fw.write("<p>" + escapeHTML(skills) + "</p>");

            fw.write("<h2>Education</h2>");
            fw.write("<p>" + escapeHTML(education) + "</p>");

            fw.write("<h2>Projects</h2>");
            fw.write("<p>" + escapeHTML(project) + "</p>");

            fw.write("</div>");
            fw.write("</body>");
            fw.write("</html>");

            fw.close();

            System.out.println("\nResume created successfully!");
            System.out.println("Open resume.html in your browser.");

        } catch (IOException e) {
            System.out.println("Error creating resume: " + e.getMessage());
        }

        sc.close();
    }
}
