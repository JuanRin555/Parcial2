public class HeaderDecorator extends ReportDecorator {
    public HeaderDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public String generateContent() {
        return "Custom Header " + super.generateContent();
    }
}
