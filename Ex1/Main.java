public class Main {
    public static void main(String[] args) {
        System.out.println("=== Student Onboarding ===");

        FakeDb db = new FakeDb();
        OnboardingPresenter presenter = new OnboardingPresenter();

        OnboardingService svc = new OnboardingService(db, presenter);

        String raw = "name=Riya;email=riya@sst.edu;phone=9876543210;program=CSE";
        svc.registerFromRawInput(raw);
    }
}