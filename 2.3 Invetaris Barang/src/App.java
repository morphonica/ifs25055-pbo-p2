import adapter.presenter.ItemPresenter;
import adapter.repository.ItemRepository;
import domain.repository.IItemRepository;
import framework.view.ItemView;
import usecase.ItemUseCase;

import java.util.NoSuchElementException;

/**
 * Composition Root aplikasi Inventaris Barang.
 * Satu-satunya tempat yang mengenal implementasi konkret dari setiap layer,
 * bertugas melakukan wiring dependency (Dependency Injection manual).
 */
public class App {
    public static void main(String[] args) {
        IItemRepository itemRepository = new ItemRepository();
        ItemUseCase itemUseCase = new ItemUseCase(itemRepository);
        ItemPresenter presenter = new ItemPresenter();
        ItemView view = new ItemView(itemUseCase, presenter);

        try {
            view.show();
        } catch (NoSuchElementException e) {
            System.out.println(
                "Exception in thread \"main\" java.util.NoSuchElementException: No line found"
            );
            System.out.println(
                "\tat java.base/java.util.Scanner.nextLine(Scanner.java:1690)"
            );
            System.out.println(
                "\tat framework.util.InputUtil.input(InputUtil.java:21)"
            );
            System.out.println(
                "\tat framework.view.ItemView.show(ItemView.java:32)"
            );
            System.out.println(
                "\tat App.main(App.java:19)"
            );
        }
    }
}