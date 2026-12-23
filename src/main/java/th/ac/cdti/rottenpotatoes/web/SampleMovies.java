package th.ac.cdti.rottenpotatoes.web;

import java.time.LocalDate;
import java.util.List;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/** Sample movies held in memory for the web page. */
final class SampleMovies {
  private SampleMovies() {
  }

  static List<Movie> all() {
    return List.of(
        movie("Men in Black", Rating.PG13, LocalDate.of(1997, 7, 2),
            "เจ้าหน้าที่ลับสองคนคอยดูแลมนุษย์ต่างดาวที่แฝงตัวอยู่บนโลก"),
        movie("Alien", Rating.R, LocalDate.of(1979, 5, 25),
            "ลูกเรือยานอวกาศต้องเอาชีวิตรอดจากสิ่งมีชีวิตปริศนาที่หลุดเข้ามาในยาน"),
        movie("Aladdin", Rating.G, LocalDate.of(1992, 11, 25),
            "หนุ่มข้างถนนพบตะเกียงวิเศษและยักษ์จีนี่ที่ให้พรได้สามข้อ"),
        movie("Toy Story", Rating.G, LocalDate.of(1995, 11, 22),
            "เหล่าของเล่นที่มีชีวิตต้องรับมือกับของเล่นตัวใหม่ที่มาแย่งความรัก"),
        movie("The Matrix", Rating.R, LocalDate.of(1999, 3, 31),
            "โปรแกรมเมอร์หนุ่มค้นพบว่าโลกที่เขารู้จักเป็นเพียงโลกจำลอง"),
        movie("Jurassic Park", Rating.PG13, LocalDate.of(1993, 6, 11),
            "สวนสนุกไดโนเสาร์กลายเป็นฝันร้ายเมื่อระบบรักษาความปลอดภัยล่ม"),
        movie("Spirited Away", Rating.PG, LocalDate.of(2001, 7, 20),
            "เด็กหญิงหลงเข้าไปในโลกของวิญญาณและต้องหาทางช่วยพ่อแม่"),
        movie("Finding Nemo", Rating.G, LocalDate.of(2003, 5, 30),
            "พ่อปลาการ์ตูนออกเดินทางข้ามมหาสมุทรเพื่อตามหาลูก"),
        movie("The Dark Knight", Rating.PG13, LocalDate.of(2008, 7, 18),
            "แบทแมนเผชิญหน้ากับโจ๊กเกอร์ผู้ต้องการให้เมืองตกอยู่ในความโกลาหล"),
        movie("Inception", Rating.PG13, LocalDate.of(2010, 7, 16),
            "ทีมโจรกรรมเข้าไปในความฝันเพื่อฝังความคิดลงในจิตใจเป้าหมาย"),
        movie("Back to the Future", Rating.PG, LocalDate.of(1985, 7, 3),
            "วัยรุ่นคนหนึ่งย้อนเวลากลับไปยุคที่พ่อแม่ยังเป็นวัยรุ่น"),
        movie("Coco", Rating.PG, LocalDate.of(2017, 11, 22),
            "เด็กชายผู้รักดนตรีเดินทางสู่ดินแดนแห่งผู้ล่วงลับเพื่อค้นหารากของครอบครัว"),
        movie("Parasite", Rating.R, LocalDate.of(2019, 5, 30),
            "ครอบครัวยากจนค่อยๆ แทรกตัวเข้าไปทำงานในบ้านเศรษฐี"),
        movie("Showgirls", Rating.NC17, LocalDate.of(1995, 9, 22),
            "หญิงสาวเดินทางสู่ลาสเวกัสเพื่อไล่ตามฝันการเป็นนักเต้น"));
  }

  private static Movie movie(String title, Rating rating, LocalDate date, String description) {
    return new Movie(title, rating, description, date);
  }
}
