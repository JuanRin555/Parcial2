public class WatermarkDecorator extends ReportDecorator {
    public WatermarkDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public String generateContent() {
        String content = super.generateContent();
        if (SystemConfiguration.getInstance().isShowWatermark()) {
            return content + " Watermark";
        }
        return content;
    }
}
