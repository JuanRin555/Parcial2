import java.time.LocalDate;

public class FooterWithDateDecorator extends ReportDecorator {
    public FooterWithDateDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public String generateContent() {
        return super.generateContent() + " Footer with Date: " + LocalDate.now() + "";
    }
}
