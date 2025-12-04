def menu():
    print("\n=== KUANTUM AMBARI KONTROL PANELİ (Python) ===")
    print("1. Yeni Nesne Ekle")
    print("2. Envanteri Listele")
    print("3. Nesne Ara")
    print("4. Çıkış")

envanter = []

while True:
    menu()
    secim = input("Seçiminiz: ")

    if secim == "1":
        isim = input("Nesne adı gir: ")
        envanter.append(isim)
        print(f"{isim} eklendi.")

    elif secim == "2":
        print("\n--- Envanter ---")
        for item in envanter:
            print("-", item)

    elif secim == "3":
        ara = input("Aranacak isim: ")
        if ara in envanter:
            print(f"{ara} bulundu.")
        else:
            print("Bulunamadı.")

    elif secim == "4":
        print("Program kapatılıyor...")
        break

    else:
        print("Geçersiz seçim!")
