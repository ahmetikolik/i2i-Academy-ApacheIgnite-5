package com.apacheIgnite.demo;

import java.util.Random;
import org.apache.ignite.client.IgniteClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		System.out.println("Basliyorrrrr......");
		
		try (IgniteClient client = IgniteClient.builder().addresses("127.0.0.1:10800").build()) {
			System.out.println("Apache Ignite Baglantisi Basarili!");

			// 1. Tabloyu SQL ile oluşturuyoruz
			client.sql().execute(null, "DROP TABLE IF EXISTS \"Subscriber\"");
			client.sql().execute(null, "CREATE TABLE \"Subscriber\" (\"customerId\" INT PRIMARY KEY, \"dataUsage\" INT, \"smsUsage\" INT, \"callUsage\" INT)");
			System.out.println("Tablo sifirlandi ve olusturuldu.");

			// 2. Başlangıç verilerini ekliyoruz
			for (int i = 1; i <= 5; i++) {
				client.sql().execute(null, "INSERT INTO \"Subscriber\" (\"customerId\", \"dataUsage\", \"smsUsage\", \"callUsage\") VALUES (?, 0, 0, 0)", i);
			}
			System.out.println("5 adet baslangic abonesi veritabanina eklendi.");

			Random random = new Random();

			// 3. Simülasyon (TUPLE YERİNE SAF SQL İLE SELECT ATIYORUZ)
			for (int i = 1; i <= 5; i++) {
				// Mükemmel çözüm: Veriyi doğrudan SQL ile çekiyoruz
				try (var rs = client.sql().execute(null, "SELECT \"customerId\", \"dataUsage\", \"smsUsage\", \"callUsage\" FROM \"Subscriber\" WHERE \"customerId\" = ?", i)) {
					if (rs.hasNext()) {
						var row = rs.next();
						
						// row.intValue(0) -> customerId, row.intValue(1) -> dataUsage vb.
						Subscriber sub = new Subscriber(
								row.intValue(0),
								row.intValue(1),
								row.intValue(2),
								row.intValue(3)
						);

						// Rastgele kullanımları ekliyoruz
						int additionalData = random.nextInt(1000) + 100;
						int additionalSms = random.nextInt(20) + 1;
						int additionalCall = random.nextInt(50) + 5;

						sub.setDataUsage(sub.getDataUsage() + additionalData);
						sub.setSmsUsage(sub.getSmsUsage() + additionalSms);
						sub.setCallUsage(sub.getCallUsage() + additionalCall);

						// Güncel halini SQL ile veritabanına yazıyoruz
						client.sql().execute(null, 
								"UPDATE \"Subscriber\" SET \"dataUsage\" = ?, \"smsUsage\" = ?, \"callUsage\" = ? WHERE \"customerId\" = ?",
								sub.getDataUsage(), sub.getSmsUsage(), sub.getCallUsage(), sub.getCustomerId()
						);
					}
				}
			}
			System.out.println("Kullanim simulasyonu tamamlandi, veriler guncellendi.");

			// 4. Son Durumu Yazdırma (YİNE SAF SQL KULLANIYORUZ)
			System.out.println("\n--- Abonelerin Son Durumu ---");
			try (var rs = client.sql().execute(null, "SELECT \"customerId\", \"dataUsage\", \"smsUsage\", \"callUsage\" FROM \"Subscriber\" ORDER BY \"customerId\"")) {
				while (rs.hasNext()) {
					var row = rs.next();
					Subscriber finalSub = new Subscriber(
							row.intValue(0),
							row.intValue(1),
							row.intValue(2),
							row.intValue(3)
					);
					System.out.println(finalSub);
				}
			}
			
			System.out.println("Gorev tamamlandi!");
			System.exit(0);

		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}
}