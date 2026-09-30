package framework.view;

import adapter.presenter.ItemPresenter;
import domain.entity.Item;
import domain.entity.SortOption;
import framework.util.InputUtil;
import java.util.NoSuchElementException;
import usecase.ItemUseCase;

/**
 * Tampilan konsol aplikasi inventaris barang.
 * Menerima input user, memanggil use case, dan menampilkan hasil via presenter.
 * Layer ini tidak mengandung logika bisnis — hanya menangani interaksi user.
 */
public class ItemView {
    /** Use case yang menjalankan operasi bisnis. */
    private final ItemUseCase itemUseCase;

    /** Presenter yang memformat hasil ke output layar. */
    private final ItemPresenter presenter;

    public ItemView(ItemUseCase itemUseCase, ItemPresenter presenter) {
        this.itemUseCase = itemUseCase;
        this.presenter = presenter;
    }

    /**
     * Menampilkan menu utama dan loop interaksi user.
     * Jika input berakhir (mis. dijalankan dari file/pipe tanpa "x"),
     * loop berhenti dengan tenang alih-alih crash.
     */
    public void show() {
        try {
            runMenuLoop();
        } catch (NoSuchElementException e) {
            // Input habis: akhiri aplikasi tanpa pesan tambahan.
        }
    }

    private void runMenuLoop() {
        boolean running = true;
        while (running) {
            presenter.showItems(itemUseCase.getAllItems());
            printMenu();

            String input = InputUtil.input("Pilih");
            switch (input) {
                case "1" -> addItem();
                case "2" -> updateStock();
                case "3" -> searchItem();
                case "4" -> sortItems();
                case "5" -> removeItem();
                case "x" -> running = false;
                default -> presenter.showInvalidChoice();
            }

            if (running) {
                System.out.println();
            }
        }
    }

    /** Mencetak opsi menu ke layar. */
    private void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Tambah");
        System.out.println("2. Ubah Stok");
        System.out.println("3. Cari");
        System.out.println("4. Urutkan");
        System.out.println("5. Hapus");
        System.out.println("x. Keluar");
    }

    /** Form menambah barang. Nama/kategori "x" membatalkan; stok harus angka > 0. */
    private void addItem() {
        System.out.println("[Menambah Barang]");

        String name = InputUtil.input("Nama (x Jika Batal)");
        if (name.equals("x")) {
            return;
        }

        Integer quantity = parseQuantity(InputUtil.input("Jumlah"));
        if (quantity == null) {
            return;
        }

        String category = InputUtil.input("Kategori (x Jika Batal)");
        if (category.equals("x")) {
            return;
        }

        Item item = itemUseCase.addItem(name, quantity, category);
        presenter.showAddSuccess(item);
    }

    /** Form ubah stok. Jumlah kosong berarti stok tidak diubah. */
    private void updateStock() {
        System.out.println("[Mengubah Stok]");

        String strId = InputUtil.input("ID Barang yang diubah (x Jika Batal)");
        if (strId.equals("x")) {
            return;
        }

        Integer id = parseId(strId);
        if (id == null) {
            return;
        }

        String strQuantity = InputUtil.input("Jumlah Baru (Kosongkan jika tidak ingin mengubah)");

        Integer quantity = null;
        if (!strQuantity.isBlank()) {
            quantity = parseQuantity(strQuantity);
            if (quantity == null) {
                return;
            }
        }

        if (itemUseCase.updateStock(id, quantity)) {
            presenter.showUpdateStockSuccess();
        } else {
            presenter.showUpdateStockFailed(id);
        }
    }

    /** Form pencarian berdasarkan nama. */
    private void searchItem() {
        System.out.println("[Mencari Barang]");

        String keyword = InputUtil.input("Kata Kunci (x Jika Batal)");
        if (keyword.equals("x")) {
            return;
        }

        presenter.showSearchResults(itemUseCase.searchItems(keyword), keyword);
    }

    /** Form pengurutan barang. */
    private void sortItems() {
        System.out.println("[Mengurutkan Barang]");
        System.out.println("Pilihan Pengurutan:");
        System.out.println("1. Nama (A-Z)");
        System.out.println("2. Nama (Z-A)");
        System.out.println("3. Jumlah (Terkecil -> Terbesar)");
        System.out.println("4. Jumlah (Terbesar -> Terkecil)");
        System.out.println("x. Batal");

        String choice = InputUtil.input("Pilih");
        if (choice.equals("x")) {
            return;
        }

        SortOption option = SortOption.fromMenuChoice(choice);
        if (option == null) {
            presenter.showInvalidSortChoice();
            return;
        }

        presenter.showSortedItems(itemUseCase.sortItems(option));
    }

    /** Form menghapus barang berdasarkan ID. */
    private void removeItem() {
        System.out.println("[Menghapus Barang]");

        String strId = InputUtil.input("[ID Barang] yang dihapus (x Jika Batal)");
        if (strId.equals("x")) {
            return;
        }

        Integer id = parseId(strId);
        if (id == null) {
            return;
        }

        if (itemUseCase.removeItem(id)) {
            presenter.showRemoveSuccess();
        } else {
            presenter.showRemoveFailed(id);
        }
    }

    /** Mengubah teks menjadi ID; menampilkan pesan error dan mengembalikan null jika bukan angka. */
    private Integer parseId(String strId) {
        try {
            return Integer.parseInt(strId.trim());
        } catch (NumberFormatException e) {
            presenter.showInvalidId();
            return null;
        }
    }

    /** Mengubah teks menjadi stok; valid jika angka dan > 0, selain itu null + pesan error. */
    private Integer parseQuantity(String strQuantity) {
        try {
            int quantity = Integer.parseInt(strQuantity.trim());
            if (quantity > 0) {
                return quantity;
            }
        } catch (NumberFormatException e) {
            // jatuh ke pesan error di bawah
        }
        presenter.showInvalidQuantity();
        return null;
    }
}
