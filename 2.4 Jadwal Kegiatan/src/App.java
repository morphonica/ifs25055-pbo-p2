import adapter.presenter.KegiatanPresenter;
import adapter.repository.KegiatanRepository;
import domain.repository.IKegiatanRepository;
import framework.view.KegiatanView;
import usecase.KegiatanUseCase;

/**
 * Composition Root aplikasi Jadwal Kegiatan.
 * Satu-satunya tempat yang mengenal implementasi konkret dari setiap layer,
 * bertugas melakukan wiring dependency (Dependency Injection manual).
 */
public class App {
    public static void main(String[] args) {
        IKegiatanRepository kegiatanRepository = new KegiatanRepository();
        KegiatanUseCase kegiatanUseCase = new KegiatanUseCase(kegiatanRepository);
        KegiatanPresenter presenter = new KegiatanPresenter();
        KegiatanView view = new KegiatanView(kegiatanUseCase, presenter);

        view.show();
        framework.util.OutputUtil.flush();
    }

    /** Dijalankan sebelum main(): siapkan buffer output. */
    static {
        framework.util.OutputUtil.install();
    }
}
