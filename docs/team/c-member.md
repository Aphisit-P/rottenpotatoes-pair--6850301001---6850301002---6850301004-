# แผนงานสมาชิก C: Implementation Review, Build, CI และ Docs

## หน้าที่

- ตรวจโค้ด implementation และ test quality
- รัน Maven verify และแก้ปัญหา build/checkstyle
- ตรวจ GitHub Actions และสิทธิ์ Pull Request
- ดูแลเอกสาร Lab

## ขั้นตอนที่ทำ

1. Pull branch `story/2-movie-filter`
2. ตรวจว่าไฟล์ `junit-platform.properties` มี glue และ publish settings ครบ
3. ตรวจ step matching กับ annotation ใน feature
4. ตรวจว่า test class ลงท้าย `Test`
5. ตรวจ implementation:
   - `Rating.fromLabel(label)` ทำงานกับ label
   - `byRating` ไม่เปลี่ยน catalog
   - `newestFirst(limit)` ส่ง `movies.size()` ไม่ใช่ค่าตัดบางส่วน
6. รัน `.\mvnw.cmd -B test`
7. ตรวจ `Tests run: 19, Failures: 0, Errors: 0, Skipped: 0`
8. รัน `.\mvnw.cmd -B verify`
9. ตรวจผล `0 Checkstyle violations`
10. Push branch แล้วตรวจ CI `Build, test and enforce the coverage gate`
11. ตรวจ Pull Request มี Description, Closes #2 และ check green
12. ใส่ผล CI/build ลง `docs/L3.md`
13. ตรวจ README/AI_LOG ไม่มีข้อมูลไม่จำเป็น

## คำสั่งตรวจ

```powershell
.\mvnw.cmd -B test
.\mvnw.cmd -B verify
git status
git log --oneline --decorate -8
```

## Definition of Done

- [ ] Test 19/19 เขียว
- [ ] Verify เขียวและ Checkstyle 0 violation
- [ ] CI เขียวบน branch และ Pull Request
- [ ] เอกสารครบภายใน `docs/`
