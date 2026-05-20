public abstract class ReportDecorator implements Report {
    protected Report decoratedReport;
    public ReportDecorator(Report decoratedReport) {
        this.decoratedReport = decoratedReport;
    }

    @Override
    public String generateContent() {
        return decoratedReport.generateContent();
    }
}
