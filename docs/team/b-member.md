# แผนงานสมาชิก B: Test Design, Lo-Fi และ Sorting

## หน้าที่

- ออกแบบ happy/sad test cases และ story card
- วาด Lo-Fi 3 หน้า
- จัดทำ sorting Gherkin
- ตรวจผล Red/Green กับ A

## ขั้นตอนที่ทำ

1. อ่าน Issue #2 และ `docs/intent/movie-filter.md`
2. สร้าง story card 7 ลักษณะ (A7) โดยไม่ใช้ implementation เป็นเหตุผล
3. วาด Lo-Fi screen 1: รายการหนัง
4. วาด screen 2: เลือก rating พร้อมทุก control ที่กดได้มี underline
5. วาด screen 3: แสดง matched results และ sad state แบบไม่มีผล
6. วาดลูกศรชี้ลำดับการกดและบันทึกไฟล์ `.svg` ใน `docs/lofi/`
7. ตรวจ Gherkin:
   - Happy: PG-13 มี Men In Black และไม่แสดง Alien
   - Sad: G ไม่มีหนังและแสดง no-movies state
8. บน branch ของ A หรือ branch แยก ให้เพิ่ม `movie_sort.feature`
9. รัน `.\mvnw.cmd -B test`
10. จับภาพ/บันทึก output ของ Red และส่งให้ A ตรวจ
11. เติม sorting step definitions อย่างสั้นและรัน Green
12. เมื่อ Green ให้ push แล้วขอ A review

## Sorting acceptance ที่ต้องการ

```gherkin
Feature: Sort movies newest first
  Scenario: Happy path - newer movie appears first
    Given a movie "Older" rated "PG" released in 1999 is in the catalog
    And a movie "Newer" rated "PG" released in 2024 is in the catalog
    When I sort movies newest first
    Then I should see "Newer" first
    And I should see "Older" second

  Scenario: Sad path - sorting an empty catalog
    When I sort movies newest first
    Then I should see no movies
```

## Definition of Done

- [ ] Lo-Fi มี happy/sad และ underline ทุก control
- [ ] Gherkin ผ่าน Red/Green evidence
- [ ] Sorting ไม่ตัดรายการ (`newestFirst(movies.size())`)
- [ ] ไม่มี Underscore ใน method annotation
- [ ] เพิ่มผลตรวจลง `docs/L3.md`
