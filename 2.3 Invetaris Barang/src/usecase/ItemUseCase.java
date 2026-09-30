package usecase;

import domain.entity.Item;
import domain.entity.SortOption;
import domain.repository.IItemRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * Use case yang menangani logika bisnis aplikasi inventaris barang.
 * Tidak melakukan I/O — hanya memproses data dan mengembalikan hasil
 * ke layer presenter/view.
 */
public class ItemUseCase {
    /** Port repository yang di-inject dari luar (Dependency Inversion). */
    private final IItemRepository itemRepository;

    public ItemUseCase(IItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    /** Mengambil semua barang. */
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    /** Menambahkan barang baru dan mengembalikan entity yang tersimpan. */
    public Item addItem(String name, int quantity, String category) {
        return itemRepository.save(name, quantity, category);
    }

    /**
     * Mengubah stok barang berdasarkan ID.
     * Jika quantity bernilai null, stok tidak diubah (update parsial).
     *
     * @return true jika barang ditemukan
     */
    public boolean updateStock(int id, Integer quantity) {
        if (itemRepository.findById(id).isEmpty()) {
            return false;
        }
        if (quantity != null) {
            itemRepository.updateQuantity(id, quantity);
        }
        return true;
    }

    /** Menghapus barang berdasarkan ID. */
    public boolean removeItem(int id) {
        return itemRepository.deleteById(id);
    }

    /** Mencari barang yang namanya mengandung kata kunci (case-insensitive). */
    public List<Item> searchItems(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return itemRepository.findAll().stream()
                .filter(item -> item.getName().toLowerCase().contains(lowerKeyword))
                .toList();
    }

    /**
     * Mengembalikan salinan daftar barang yang sudah diurutkan, tanpa mengubah
     * urutan data asli di penyimpanan.
     */
    public List<Item> sortItems(SortOption option) {
        List<Item> items = new ArrayList<>(itemRepository.findAll());
        items.sort(option.comparator());
        return items;
    }
}
