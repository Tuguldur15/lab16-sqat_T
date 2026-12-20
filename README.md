# F.CSA313 — Лаборатори №16: Эцсийн нэгтгэсэн даалгавар (lab16-final)

- Овог, нэр: Т.Төгөлдөр
- Оюутны код: B242270050
- Репозитори: https://github.com/Tuguldur15/lab16-sqat_T
- Салбар: feature/mutation (PR #1 merge хийгдсэн d9dfb96, одоогийн commit 551b6f3)

## Орчны хувилбарууд (results/versions.txt)

java version "25.0.2" 2026-01-20 LTS
Java(TM) SE Runtime Environment (build 25.0.2+10-LTS-69)
Java HotSpot(TM) 64-Bit Server VM (build 25.0.2+10-LTS-69, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: /opt/homebrew/Cellar/maven/3.10.0/libexec
Java version: 27.0.1.0.3, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk/27.0.1.0.3/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "mac os x", version: "26.0", arch: "aarch64", family: "mac"

## Тест дизайн ба хамгаалалт

Эквивалент ангилал (EP), заагийн утга (BVA) болон тестийн төлөвлөгөөг кодоос өмнө test-design.md дээр бөглөж 7357b06 commit-оор оруулсан. main руу шууд push хийхэд GitHub rule (GH013, Required status check "build" is expected) татгалзсан хариуг results/direct-push-rejected.txt файлд хадгалсан.

## Алдааны хүснэгт

| № | Мөр / Commit | Спецификаци | Баригч тест (results/mvn-test-red.txt) | Төрөл |
|---|--------------|--------------|------------------------------------------|-------|
| 1 | TicketPricing.java (8a332bf) | age доод зааг (age <= 5 үед 0) | TicketPricingSpecTest.basePriceAtBoundaries:20 (expected 5000, actual 0) | Зааг / Нөхцөл |
| 2 | TicketPricing.java (98db262) | Ахмадын зааг (age >= 65) | TicketPricingSpecTest.basePriceAtBoundaries:20 (expected 4000, actual 10000) | Зааг / Нөхцөл |
| 3 | 55-р мөр (8a69856 verify ба 8a32d1b style) | Амралтын өдөр ба бүлгийн хөнгөлөлтийн тооцоолол | TicketPricingSpecTest.finalPriceRules:39 (expected 12000/10200, actual 10500/8925) | Логик / Илэрхийлэл |

Засварын дараа results/mvn-verify-fixed.txt дээр Checkstyle 0 зөрчил, TicketPricingSpecTest 15/15, TicketPricingTest 8/8 (нийт 23 тест, 0 алдаа) болж BUILD SUCCESS гарсан.

## PIT Mutation Testing

- results/pit-start.txt: Line Coverage 18/18 (100%), Generated 31 mutations Killed 23 (74%).
- results/pit-before.txt: Line Coverage 18/18 (100%), Generated 32 mutations Killed 32 (100%).
- results/pit-after.txt: Line Coverage 18/18 (100%), Generated 32 mutations Killed 32 (100%), Test Strength 100%, 102 тест ажилласан.

Эхэнд мөрийн хамралт 100% байсан ч mutation score 74% гарсан нь тестүүд мөрийг ажиллуулсан ч зарим нөхцөл, заагийн өөрчлөлтийг унагаж чадаагүйтэй холбоотой. Зааг болон дүрмийн тестүүдийг нэмснээр pit-before.txt дээр бүх мутант устсан тул амьд мутант үлдээгүй. Харин нийт мутантын тоо 31-ээс 32 болсон нь 55-р мөрийн засвар (8a69856 commit-тэй холбоотой өөрчлөлт) нэмэлт мутант үүсгэх боломж олгосонтой холбоотой.

## Нотолгооны файлууд

results/versions.txt, results/mvn-verify-start.txt, results/jacoco-start.csv, results/pit-start.txt, results/direct-push-rejected.txt, results/mvn-test-red.txt, results/mvn-verify-fixed.txt, results/pit-before.txt, results/pit-after.txt.

## Дүгнэлт

Энэ лабораторийн ажлаар спецификацийн дагуу тест дизайн хийж, алдааг илрүүлэн засах урсгалыг feature/spec-tests болон feature/mutation салбаруудаар хэрэгжүүллээ. Эхлэлийн 8 тест бүгд ногоон байсан ч basePrice болон finalPrice-ийн зааг, хөнгөлөлтийн зөрүүг барьж чадаагүй нь хамралт дангаараа чанарын баталгаа биш болохыг харуулав. @ParameterizedTest-аар бичсэн заагийн тестүүд улаан гаралт (mvn-test-red.txt) өгч, 1-р болон 2-р алдааны шалтгааныг тодорхой болгосон. Гурав дахь алдааны засвар болон 55-р мөртэй холбоотой өөрчлөлт (8a69856, 8a32d1b) нь mvn-verify-fixed.txt-ийг ногоон болгоод зогсохгүй PIT-ийн мутантын тоог 32 болгосон. PIT-ийн эхний 74% (31 мутант) үр дүн сүүлд 100% (32/32) болж, мөрийн хамралт ба mutation score-ийн ялгаа тодорхой харагдлаа. Branch protection-ийн улмаас main руу шууд push хийх боломжгүй болж, PR #1-ийн улаанаас ногоон болсон түүх хадгалагдсан. Self-review-ийн inline сэтгэгдлүүд нь тестийн нэршил ба заагийн нөхцөлийг дахин нягтлахад дэмжлэг болсон. Бодит төсөлд ч шаардлагад суурилсан тест, Checkstyle, JaCoCo, PIT-ийг CI дээр хамтад нь ажиллуулах нь регрессийг эрт барих арга юм. Түүнчлэн PIT-ийн тайланд амьд мутант үлдээгүй нь нэгж тестүүдийн assertion-ийн чанар эхний үеэс эрс сайжирсныг илтгэнэ. Эцсийн шалгалтаар шинэ хавтсанд mvn clean verify ажиллуулж, репогийн нэрийн зөрүүг (lab16-sqat_T vs lab16-sqat) нягталснаар илгээхэд бэлэн боллоо.
