package domain.repository;

import domain.entity.Item;
import java.util.List;
import java.util.Optional;

/**
 * Port (kontrak) penyimpanan barang.
 * Didefinisikan di layer domain agar use case tidak bergantung pada
 * implementasi penyimpanan tertentu.
 */
public interface IItemRepository {
    /** Mengambil salinan seluruh barang. */
    List<Item> findAll();

    /** Mencari barang berdasarkan ID. */
    Optional<Item> findById(int id);

    /** Menyimpan barang baru; repository yang membuat ID unik. */
    Item save(String name, int quantity, String category);

    /** Mengubah stok barang. Mengembalikan false jika ID tidak ditemukan. */
    boolean updateQuantity(int id, int quantity);

    /** Menghapus barang. Mengembalikan false jika ID tidak ditemukan. */
    boolean deleteById(int id);
}
