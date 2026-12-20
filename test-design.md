# Lab 16 — Test Design (EP + BVA)

Спецификацийн үндсэн эх сурвалж: `TicketPricing` Javadoc. Код дотор зөрүү байж болзошгүй тул эхлээд хүлээгдэх утгыг гараар тооцож оруулав.

## 1. basePrice(age) — Equivalence Partitioning
- E1: age < 0 -> IllegalArgumentException (хүчингүй доод)
- E2: age > 120 -> IllegalArgumentException (хүчингүй дээд)
- E3: 0..5 -> 0 (багачууд)
- E4: 6..17 -> 5000 (хүүхэд)
- E5: 18..64 -> 10000 (том хүн)
- E6: 65..120 -> 4000 (ахмад)

## 2. finalPrice(age, weekend, groupSize) — Equivalence Partitioning
- F1: groupSize < 1 -> IllegalArgumentException
- F2: weekend=false, groupSize 1..9 -> basePrice(age)
- F3: weekend=true, groupSize 1..9 -> (int)(basePrice * 1.2)
- F4: weekend=false, groupSize >= 10 -> (int)(basePrice * 0.85)
- F5: weekend=true, groupSize >= 10 -> 20% нэмээд дараа нь 15% хасна (int)

Тооцооны жишээ (age=18, base=10000):
- weekend=true, groupSize=10: 10000 * 1.2 = 12000 -> 12000 * 0.85 = 10200

## 3. BVA (зааг утгууд)
- age зааг: (-1, 0), (5, 6), (17, 18), (64, 65), (120, 121)
- groupSize зааг: (0, 1), (9, 10)

## 4. Test Plan
| Дуудлага | Хүлээгдэх үр дүн | Эх |
|---|---|---|
| basePrice(-1) | IllegalArgumentException | E1, BVA |
| basePrice(0) | 0 | E3, BVA |
| basePrice(5) | 0 | E3, BVA |
| basePrice(6) | 5000 | E4, BVA |
| basePrice(17) | 5000 | E4, BVA |
| basePrice(18) | 10000 | E5, BVA |
| basePrice(64) | 10000 | E5, BVA |
| basePrice(65) | 4000 | E6, BVA |
| basePrice(120) | 4000 | E6, BVA |
| basePrice(121) | IllegalArgumentException | E2, BVA |
| finalPrice(18, false, 0) | IllegalArgumentException | F1, BVA |
| finalPrice(18, false, 1) | 10000 | F2, BVA |
| finalPrice(18, true, 9) | 12000 | F3, BVA |
| finalPrice(18, false, 10) | 8500 | F4, BVA |
| finalPrice(18, true, 10) | 10200 | F5, BVA |
