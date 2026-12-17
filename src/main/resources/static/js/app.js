/* =====================================================================
   SISTEM INFORMASI RENTAL MOBIL - FRONTEND SCRIPT
   Catatan: script ini HANYA untuk interaksi UI (sidebar, modal hapus,
   auto-dismiss alert, estimasi harga). Semua pengambilan data ke backend
   dilakukan oleh frontend controller melalui RestTemplate.
   ===================================================================== */
document.addEventListener('DOMContentLoaded', function () {
    // -----------------------------------------------------------------
    // 1. Sidebar mobile
    // -----------------------------------------------------------------
    const sidebar = document.getElementById('sidebar');
    const toggle = document.getElementById('sidebarToggle');
    let overlay = document.querySelector('.sidebar-overlay');

    if (sidebar && toggle) {
        if (!overlay) {
            overlay = document.createElement('div');
            overlay.className = 'sidebar-overlay';
            document.body.appendChild(overlay);
        }
        const openSidebar = () => {
            sidebar.classList.add('show');
            overlay.classList.add('show');
        };
        const closeSidebar = () => {
            sidebar.classList.remove('show');
            overlay.classList.remove('show');
        };
        toggle.addEventListener('click', openSidebar);
        overlay.addEventListener('click', closeSidebar);
    }

    // -----------------------------------------------------------------
    // 2. Modal konfirmasi hapus
    //    Tombol pemicu memiliki:
    //      data-bs-toggle="modal" data-bs-target="#deleteModal"
    //      data-delete-url="..."  -> action form hapus
    //      data-delete-name="..." -> nama item yang ditampilkan
    // -----------------------------------------------------------------
    const deleteModal = document.getElementById('deleteModal');
    if (deleteModal) {
        deleteModal.addEventListener('show.bs.modal', function (event) {
            const trigger = event.relatedTarget;
            if (!trigger) {
                return;
            }
            const url = trigger.getAttribute('data-delete-url');
            const name = trigger.getAttribute('data-delete-name') || 'data ini';

            const form = document.getElementById('deleteForm');
            const label = document.getElementById('deleteItemName');
            if (form && url) {
                form.setAttribute('action', url);
            }
            if (label) {
                label.textContent = name;
            }
        });
    }

    // -----------------------------------------------------------------
    // 3. Auto-dismiss notifikasi setelah 6 detik
    // -----------------------------------------------------------------
    document.querySelectorAll('.alert-auto-dismiss').forEach(function (el) {
        setTimeout(function () {
            if (window.bootstrap && bootstrap.Alert) {
                bootstrap.Alert.getOrCreateInstance(el).close();
            }
        }, 6000);
    });

    // -----------------------------------------------------------------
    // 4. Estimasi total harga di form penyewaan
    //    (hanya tampilan bantu; nilai final tetap dihitung backend)
    // -----------------------------------------------------------------
    const mobilSelect = document.getElementById('mobilId');
    const tglSewa = document.getElementById('tanggalSewa');
    const tglKembali = document.getElementById('tanggalRencanaKembali');
    const estimasi = document.getElementById('estimasiTotal');
    const estimasiHari = document.getElementById('estimasiHari');

    if (mobilSelect && tglSewa && tglKembali && estimasi) {
        const rupiah = new Intl.NumberFormat('id-ID');

        const hitungEstimasi = () => {
            const option = mobilSelect.options[mobilSelect.selectedIndex];
            const harga = option ? parseFloat(option.getAttribute('data-harga') || '0') : 0;

            if (!mobilSelect.value || !tglSewa.value || !tglKembali.value) {
                estimasi.textContent = 'Rp 0';
                if (estimasiHari) {
                    estimasiHari.textContent = 'Pilih mobil dan tanggal terlebih dahulu';
                }
                return;
            }

            const mulai = new Date(tglSewa.value);
            const selesai = new Date(tglKembali.value);
            const hari = Math.round((selesai - mulai) / 86400000);

            if (hari <= 0) {
                estimasi.textContent = 'Tanggal tidak valid';
                estimasi.classList.add('text-danger');
                if (estimasiHari) {
                    estimasiHari.textContent = 'Tanggal rencana kembali harus setelah tanggal sewa';
                }
                return;
            }

            estimasi.classList.remove('text-danger');
            estimasi.textContent = 'Rp ' + rupiah.format(harga * hari);
            if (estimasiHari) {
                estimasiHari.textContent = harga > 0
                    ? 'Rp ' + rupiah.format(harga) + ' x ' + hari + ' hari'
                    : hari + ' hari';
            }
        };

        [mobilSelect, tglSewa, tglKembali].forEach(function (el) {
            el.addEventListener('change', hitungEstimasi);
            el.addEventListener('input', hitungEstimasi);
        });
        hitungEstimasi();
    }
});
