public class ReportFactory {
    public Report createReport(String type) {
        String resolvedType = type;
        if (resolvedType == null || resolvedType.trim().isEmpty()) {
            resolvedType = SystemConfiguration.getInstance().getDefaultFormat();
        }

        switch (resolvedType.toLowerCase()) {
            case "pdf":
                return new PdfReport();
            case "excel":
                return new ExcelReport();
            case "html":
                return new HtmlReport();
            default:
                throw new IllegalArgumentException("Unknown report type: " + resolvedType);
        }
    }
}
