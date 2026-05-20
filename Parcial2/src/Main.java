public class Main {
    public static void main(String[] args) {
        System.out.println("\n=== Punto 1 ===");

        ReportFactory factory1 = new ReportFactory();

        String[] types = {"pdf", "excel", "html"};

        for (String type : types) {
            Report report = factory1.createReport(type);
            System.out.println("Generated: " + report.generateContent());
            }
        
        System.out.println("\n=== Punto 2 ===");

        Report baseReport = new PdfReport();
        System.out.println("Base report: " + baseReport.generateContent());

        Report withHeader = new HeaderDecorator(baseReport);
        System.out.println("With header: " + withHeader.generateContent());

        Report withHeaderAndWatermark = new WatermarkDecorator(withHeader);
        System.out.println("With header + watermark: " + withHeaderAndWatermark.generateContent());

        Report excelWithFooter = new FooterWithDateDecorator(new ExcelReport());
        System.out.println("Excel with footer: " + excelWithFooter.generateContent());

        Report fullyDecorated = new WatermarkDecorator(new HeaderDecorator(new FooterWithDateDecorator(new HtmlReport())));
        System.out.println("Fully decorated HTML: " + fullyDecorated.generateContent());

        System.out.println("\n=== Punto 3 ===");

        SystemConfiguration config = SystemConfiguration.getInstance();

        System.out.println("Initial Configuration ");
        System.out.println("Output Directory: " + config.getOutputDirectory());
        System.out.println("Default Format: " + config.getDefaultFormat());
        System.out.println("Show Watermark: " + config.isShowWatermark());

        ReportFactory factory2 = new ReportFactory();

        System.out.println("\nReport with default format (watermark ON)");
        Report defaultReport = factory2.createReport(null);
        Report withWatermark = new WatermarkDecorator(new HeaderDecorator(defaultReport));
        System.out.println("Result: " + withWatermark.generateContent());

        System.out.println("\nChanging configuration ");
        config.setDefaultFormat("excel");
        config.setShowWatermark(false);
        config.setOutputDirectory("/reports/archive");
        System.out.println("Output Directory: " + config.getOutputDirectory());
        System.out.println("Default Format: " + config.getDefaultFormat());
        System.out.println("Show Watermark: " + config.isShowWatermark());

        System.out.println("\nReport with updated config (watermark OFF)");
        Report updatedReport = factory2.createReport("");
        Report updatedWithWatermark = new WatermarkDecorator(new HeaderDecorator(updatedReport));
        System.out.println("Result: " + updatedWithWatermark.generateContent());
    }
}
