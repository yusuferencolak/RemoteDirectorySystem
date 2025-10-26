# python-client/client.py

import sys

# BURASI KRİTİK: Thrift'in ürettiği "rds_client" klasörünü bulabilmesi için
# Python'a mevcut çalışma dizinini (kök dizinini) aramasını söyleriz.
sys.path.append('.')

from thrift.transport import TSocket, TTransport
from thrift.protocol import TBinaryProtocol
from thrift.Thrift import TException

# Thrift tarafından üretilen kendi servislerimiz
from rds_client.service import DirectoryService
from rds_client.service.ttypes import IOError


def main():
    host = 'localhost'
    port = 9090

    # 1. Transport ve Protokol katmanını oluştur (Ağ iletişimi)
    transport = TSocket.TSocket(host, port)
    transport = TTransport.TBufferedTransport(transport)
    protocol = TBinaryProtocol.TBinaryProtocol(transport)

    # 2. RPC İstemci İskeletini (Stub) oluştur
    client = DirectoryService.Client(protocol)

    try:
        transport.open()
        print(f"Java Server'a Bağlanıldı: {host}:{port}")

        # Sunucu makinesinde var olan bir klasör yolu (Mac/Linux/Docker için)
        remote_path = "/etc"

        print(f"\nRPC Çağrısı gönderiliyor: listDirectory({remote_path})")

        # 3. RPC Çağrısı (Uzak fonksiyonu yerel gibi çağırıyoruz)
        file_list = client.listDirectory(remote_path)

        print("--- Uzaktan Alınan Klasör İçeriği (Python Tarafında Görüntüleniyor) ---")
        for item in file_list:
            print(f"- {item}")
        print("---------------------------------------------------------")

    except IOError as e:
        # RPC Hata Yönetimi
        print(f"\n[RPC UYGULAMA HATASI] Kod: {e.errorCode}, Mesaj: {e.message}")

    except TException as e:
        # İletişim Hatası
        print(f"\n[RPC İLETİŞİM HATASI] Sunucuya bağlantı kurulamadı veya koptu: {e}")

    finally:
        if transport.isOpen():
            transport.close()
        print("Bağlantı Kapatıldı.")


if __name__ == "__main__":
    main()
