public class Controller {

    private View view;
    private Model model;

    public Controller(View view, Model model) {
        this.view = view;
        this.model = model;

        view.setListener(e -> zatwierdz());
    }

    private void zatwierdz() {

        String tekst = view.getWiekTekst();

        if (tekst.isEmpty()) {
            view.pokazKomunikat("Podaj wiek!");
            return;
        }

        if (!tekst.matches("\\d+")) {
            view.pokazKomunikat("Wiek musi być liczbą!");
            return;
        }

        int wiek = Integer.parseInt(tekst);
        boolean regulamin = view.getRegulamin();

        if (model.sprawdzRejestracje(wiek, regulamin)) {
            view.pokazKomunikat("Rejestracja pomyślna!");
        } else {
            view.pokazKomunikat("Wymagany wiek 18+ i akceptacja regulaminu!");
        }
    }
}
