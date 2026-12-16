# Лаб 15 — Git workflow, PR review, CI

**Оюутан:** Т. Оюунжаргал  
**Оюутны код:** B232270149  
**Ажилласан хэлбэр:** Ганцаараа

## Орчны хувилбар

`results/versions.txt`-ийн хувилбарын гаралт:

```text
java version "21.0.2" 2024-01-16 LTS
Java(TM) SE Runtime Environment (build 21.0.2+13-LTS-58)
Apache Maven 3.9.9
Java version: 21.0.2, vendor: Oracle Corporation
```

Лабораторийн заавар Temurin JDK 17 шаардсан боловч энэ компьютер дээр Oracle JDK 21 суусан
байв. Maven төслийг Java 17 release-ээр хөрвүүлдэг ч ажлыг JDK 17 дээр ажиллуулаагүй.

## Хэсэг 1 — Репозитор ба main хамгаалалт

Public репозитор: [oyuko123/F.CSA313-Lab15](https://github.com/oyuko123/F.CSA313-Lab15).
`main` дээр pull request шаарддаг branch protection идэвхтэй. `build` status check заавал
ногоон, branch шинэ байх ёстой; force push болон устгал хаалттай, admin-д ч дүрэм үйлчилнэ.
Соло хувилбар тул шаардлагатай approval 0. Шууд push-ийн бодит татгалзалт
[`results/direct-push-rejected.txt`](./results/direct-push-rejected.txt)-д байна:
`GH006: Protected branch update failed`, `Changes must be made through a pull request`,
мөн `Required status check "build" is expected`.

Starter baseline [`results/mvn-verify-start.txt`](./results/mvn-verify-start.txt)-д
Checkstyle 0 зөрчил, 4 тест, JaCoCo coverage gate амжилттай гарсан.

## Хэсэг 2 — PR #1: multiply, divide

[PR #1](https://github.com/oyuko123/F.CSA313-Lab15/pull/1) нь `multiply`, бүхэл тоон
`divide` болон тестүүдийг нэмсэн. `b == 0` үед `IllegalArgumentException` заасан мессежтэй
шиднэ. Тестүүд эерэг, тэг, сөрөг оролт, бутархай үр дүнгийн тэг рүү таслалт, тэг
хуваагчийн төрөл/мессеж, `int` хязгаарын overflow зан төлөвийг шалгана. PR-ын эцсийн
өөрчлөлтийн дараа 14 тест, Checkstyle, JaCoCo бүгд амжилттай болсон; локал гаралт
[`results/mvn-verify-pr1.txt`](./results/mvn-verify-pr1.txt)-д хадгалагдсан. GitHub Actions
`build` check мөн [ногоон](https://github.com/oyuko123/F.CSA313-Lab15/actions/runs/49792103568).

## Хэсэг 3 — Хүний нүдээр соло review

Нэг цагийн дараа PR #1 дээр checklist-ийн correctness/BVA чиглэлээр хоёр бодит inline асуулт
бичсэн. Хоёуланд нь PR thread дээр хариулж, type-limit тестүүд нэмж push хийсний дараа
өөрийн PR-ыг squash merge хийсэн.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `multiply`-ийн `int` overflow-ийн үр дүнг тестлэх үү, эсвэл wraparound-ийг зориудын гэрээ гэж тодруулах уу? | Зөв байдал / BVA | Зөвшөөрсөн: `Integer.MAX_VALUE * 2` тест нэмж Java `int` wraparound-ийг баримтжуулсан. |
| `Integer.MIN_VALUE / -1` тохиолдлыг хамруулах уу? Java `int` division энэ үед утгыг буцаан wrap хийдэг. | Зөв байдал / BVA | Зөвшөөрсөн: уг тохиолдлын тест нэмсэн; арифметикийг өөрчлөхгүй, одоогийн Java `int` зан төлөвийг тогтоосон. |

AI-ийн урьдчилсан review-ийн олдвор ба хариу [`review-ai.md`](./review-ai.md)-д байна:
хуваах exception-ийн мессежийг шалгах болон сөрөг хуваагчтай хуваалтыг тестлэхийг санал
болгосон. Эдгээр хоёр тест PR #1-д орсон.

## Хэсэг 4 — PR #2: Checkstyle-аас coverage хүртэл

[PR #2](https://github.com/oyuko123/F.CSA313-Lab15/pull/2) гурван commit-той.
Эхний commit GitHub Actions дээр Checkstyle-ийн зургаан зөрчлөөр унасан
([run 5](https://github.com/oyuko123/F.CSA313-Lab15/actions/runs/49792503914));
`results/pr2-1-checkstyle.txt`-д `You have 6 Checkstyle violations` байна.
Хоёр дахь commit нэршил, хаалт, зайг зассаны дараа JaCoCo дээр унасан
([run 6](https://github.com/oyuko123/F.CSA313-Lab15/actions/runs/49792879664)):
`results/pr2-2-coverage.txt`-д `lines covered ratio is 0.70, but expected minimum is 0.80`
гэж байна. Гурав дахь commit тест нэмж build-ийг ногоон болгосон
([run 7](https://github.com/oyuko123/F.CSA313-Lab15/actions/runs/49793077908));
`results/pr2-3-green.txt`-д 17 тест амжилттай, бүх coverage check биелсэн байна.

Эхний логт JaCoCo гараагүй нь Maven lifecycle-тэй холбоотой: Checkstyle `validate`
үе шатанд ажиллаж, зөрчил илэрвэл build зогсоно. JaCoCo report/check нь дараах `verify`
үе шатанд ажилладаг тул Checkstyle унасан commit-д түүнд хүрээгүй.

## Дүгнэлт

Хүний review-ээр `int` хязгаар дээрх тооцооллын зан төлөв шиг CI дангаараа зорилго, гэрээг тогтоож чаддаггүй асуултуудыг ил болголоо.  
CI нь Checkstyle зөрчил, тестийн алдаа, 80%-ийн coverage босгыг давтагдах байдлаар барьж авсан.  
PR #1-ийн хоёр inline асуултад хариулж хязгаарын тест нэмж, дараа нь PR-ыг merge хийсэн.  
PR #2 дээр эхлээд style gate, дараа нь coverage gate унаж, засвар бүрийн дараах үр дүн GitHub Checks-д үлдсэн.  
Жижиг өөрчлөлт бүрийг тусдаа commit болгон шалгах нь алдааны эх үүсвэрийг ойлгоход хялбар байв.  
Локал `mvn verify` нь push хийхээс өмнө асуудлыг урьдчилан илрүүлэхэд хэрэгтэй байсан.  
Хүний review болон CI өөр өөр төрлийн эрсдэлийг нөхөж байгааг энэ ажлын урсгал харууллаа.  
Энэ процессыг курсын төслүүдэд ашиглах нь зүйтэй гэж үзэж байна.

## Тайлангийн эцсийн PR

Энэ README, `review-ai.md`, version болон build evidence файлуудыг `docs: report` PR-аар
илгээв; шууд `main`-д push хийгээгүй.
