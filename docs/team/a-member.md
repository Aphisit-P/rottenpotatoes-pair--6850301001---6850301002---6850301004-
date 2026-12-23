# แผนงานสมาชิก A: Repository, Process และ Red/Green

## หน้าที่

- ควบคุม Issue, branch, commit และ repository
- สื่อสารกับ customer proxy เพื่อยืนยัน story
- ตรวจ draft ของ AI และ Red/Green evidence
- Review Pull Request และอนุมัติ

## ขั้นตอน

1. Pull main ให้ตรง origin
2. คง Issue #2 เป็น scope ของ story
3. สร้าง branch `story/2-movie-filter`
4. Commit Intent ก่อน draft
5. เก็บ AI draft และ review อย่างน้อย 3 แถว
6. ตรวจ feature มี happy และ sad
7. รัน Red และบันทึก `Errors: 2`
8. รัน Green และบันทึก `Tests run: 15`
9. ติดต่อ B สำหรับ sorting Red/Green
10. ติดต่อ C สำหรับ verify และ CI
11. เปิด Pull Request โดยใส่ `Closes #2`
12. Review code, ตรวจ approval และ CI
13. เมื่อตรวจครบ ให้อนุญาตให้ B merge
14. Pull main และทำ smoke verify อีกครั้ง

## VS Code commands

```powershell
git pull --ff-only origin main
git switch -c story/2-movie-filter
.\mvnw.cmd -B test
.\mvnw.cmd -B verify
git status
git push -u origin story/2-movie-filter
```
