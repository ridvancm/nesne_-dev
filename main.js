const readline = require("readline");

// Kullanıcı girişi için arayüz
const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout
});

// Envanter dizisi
let envanter = [];

function menuGoster() {
  console.log("\n=== KUANTUM AMBARI KONTROL PANELİ ===");
  console.log("1. Yeni Nesne Ekle");
  console.log("2. Envanteri Listele");
  console.log("3. Programı Kapat");
  rl.question("Seçiminizi girin: ", secim => {
    switch (secim) {
      case "1":
        nesneEkle();
        break;
      case "2":
        listele();
        break;
      case "3":
        console.log("Program kapatılıyor...");
        rl.close();
        break;
      default:
        console.log("Geçersiz seçim!");
        menuGoster();
    }
  });
}

function nesneEkle() {
  rl.question("Nesnenin adını girin: ", ad => {
    rl.question("Nesnenin miktarını girin: ", miktar => {
      envanter.push({ ad, miktar: parseInt(miktar) });
      console.log("Nesne başarıyla eklendi!");
      menuGoster();
    });
  });
}

function listele() {
  console.log("\n--- Envanter Listesi ---");
  if (envanter.length === 0) {
    console.log("Envanter boş.");
  } else {
    envanter.forEach((urun, i) => {
      console.log(`${i + 1}. ${urun.ad} - ${urun.miktar} adet`);
    });
  }
  menuGoster();
}

menuGoster();
