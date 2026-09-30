package adapter.presenter;

import domain.entity.Item;
import java.util.List;

/**
 * Presenter yang memformat seluruh output aplikasi ke layar.
 * Format tampilan sengaja dipisahkan dari entity (entity tanpa toString()).
 */
public class ItemPresenter {

    /** Format satu barang: {@code <id> | <nama> | <jumlah> | <kategori>}. */
    private String format(Item item) {
        return String.format("%d | %s | %d | %s",
                item.getId(), item.getName(), item.getQuantity(), item.getCategory());
    }

    private void printList(List<Item> items, String header, String emptyMessage) {
        System.out.println(header);
        if (items.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Item item : items) {
            System.out.println(format(item));
        }
    }

    public void showItems(List<Item> items) {
        printList(items, "Daftar Barang:", "- Data barang belum tersedia!");
    }

    public void showSearchResults(List<Item> items, String keyword) {
        printList(items, "Hasil Pencarian: \"" + keyword + "\"", "- Barang tidak ditemukan!");
    }

    public void showSortedItems(List<Item> items) {
        printList(items, "Daftar Barang (Terurut):", "- Data barang belum tersedia!");
    }

    public void showAddSuccess(Item item) {
        System.out.println("Berhasil menambah barang: " + format(item));
    }

    public void showUpdateStockSuccess() {
        System.out.println("Berhasil mengubah stok barang.");
    }

    public void showUpdateStockFailed(int id) {
        System.out.println("[!] Gagal mengubah stok barang dengan ID: " + id + ".");
    }

    public void showRemoveSuccess() {
        System.out.println("Berhasil menghapus barang.");
    }

    public void showRemoveFailed(int id) {
        System.out.println("[!] Gagal menghapus barang dengan ID: " + id + ".");
    }

    public void showInvalidChoice() {
        System.out.println("[!] Pilihan tidak dimengerti.");
    }

    public void showInvalidSortChoice() {
        System.out.println("[!] Pilihan tidak valid!");
    }

    public void showInvalidId() {
        System.out.println("[!] ID tidak valid!");
    }

    public void showInvalidQuantity() {
        System.out.println("[!] Jumlah stok tidak valid!");
    }
}
