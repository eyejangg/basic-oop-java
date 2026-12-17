<<<<<<< HEAD
# Basic OOP Java

แบบฝึกหัดพื้นฐานการเขียนโปรแกรมเชิงวัตถุ (OOP) ด้วยภาษา Java แบ่งเป็น 4 แล็บ เรียงจากง่ายไปยาก

## คำศัพท์ที่ควรรู้ก่อน

| คำ | ความหมาย | ตัวอย่างในโปรเจกต์ |
|---|---|---|
| Class | พิมพ์เขียวของสิ่งที่เราจะสร้าง | `Student`, `BankAccount` |
| Object | ของจริงที่สร้างจาก Class | `student1`, `Account1` |
| Attribute | ข้อมูลที่ Object เก็บไว้ | `name`, `score`, `balance` |
| Method | สิ่งที่ Object ทำได้ | `calculateGrade()`, `deposit()` |
| Constructor | ส่วนที่กำหนดค่าเริ่มต้นตอนสร้าง Object | `new Student("Alice", 85)` |
| Encapsulation | ซ่อนข้อมูลด้วย `private` แล้วเข้าถึงผ่าน Method | `getBalance()` |

## โครงสร้างโปรเจกต์

```
=======
Basic OOP Java

แบบฝึกหัดพื้นฐานการเขียนโปรแกรมเชิงวัตถุ (OOP) ด้วยภาษา Java แบ่งเป็น 4 แล็บ เรียงจากง่ายไปยาก

คำศัพท์ที่ควรรู้ก่อน
คำ	ความหมาย	ตัวอย่างในโปรเจกต์
Class	พิมพ์เขียวของสิ่งที่เราจะสร้าง	Student, BankAccount
Object	ของจริงที่สร้างจาก Class	student1, Account1
Attribute	ข้อมูลที่ Object เก็บไว้	name, score, balance
Method	สิ่งที่ Object ทำได้	calculateGrade(), deposit()
Constructor	ส่วนที่กำหนดค่าเริ่มต้นตอนสร้าง Object	new Student("Alice", 85)
Encapsulation	ซ่อนข้อมูลด้วย private แล้วเข้าถึงผ่าน Method	getBalance()
โครงสร้างโปรเจกต์
>>>>>>> 059c45383280e03718c5521c77ae664e2a72dabd
basic-oop-java/
├── lab1/   Student.java, StudentDemo.java
├── lab2/   Student.java, StudentDemo.java
├── lab3/   Student.java, StudentDemo.java
└── lab4/   BankAccount.java, BankAccountDemo.java
<<<<<<< HEAD
```

ไฟล์ที่ลงท้ายด้วย `Demo` คือไฟล์ที่มี `main` ใช้สั่งรันโปรแกรม

## วิธีรัน

ต้องติดตั้ง JDK ก่อน จากนั้นรันคำสั่งที่โฟลเดอร์หลักของโปรเจกต์ (ไม่ต้อง `cd` เข้าไปในโฟลเดอร์แล็บ)

```bash
=======

ไฟล์ที่ลงท้ายด้วย Demo คือไฟล์ที่มี main ใช้สั่งรันโปรแกรม

วิธีรัน

ต้องติดตั้ง JDK ก่อน จากนั้นรันคำสั่งที่โฟลเดอร์หลักของโปรเจกต์ (ไม่ต้อง cd เข้าไปในโฟลเดอร์แล็บ)

bash
>>>>>>> 059c45383280e03718c5521c77ae664e2a72dabd
git clone https://github.com/eyejangg/basic-oop-java.git
cd basic-oop-java

javac -encoding UTF-8 lab1/*.java
java lab1.StudentDemo
<<<<<<< HEAD
```

แล็บ 2 และ 3 ให้เปลี่ยนเลข `lab1` เป็น `lab2` หรือ `lab3` ส่วนแล็บ 4 ใช้

```bash
javac -encoding UTF-8 lab4/*.java
java lab4.BankAccountDemo
```

หากภาษาไทยแสดงเป็นตัวอักษรแปลก ๆ บน Windows ให้พิมพ์ `chcp 65001` แล้วรันด้วย `java -Dstdout.encoding=UTF-8 lab4.BankAccountDemo`

## Lab 1: Class และ Object

สร้างคลาส `Student` ที่มี `name` และ `score` พร้อมเมธอด `calculateGrade()` สำหรับตัดเกรด

```java
Student student1 = new Student();
student1.name = "Alice";
student1.score = 85;
```

เกณฑ์การตัดเกรด

| คะแนน | เกรด |
|---|---|
| 80 ขึ้นไป | A |
| 70 ถึงน้อยกว่า 80 | B |
| 60 ถึงน้อยกว่า 70 | C |
| 50 ถึงน้อยกว่า 60 | D |
| น้อยกว่า 50 | F |

ผลลัพธ์

```
Alice: A
Eye: B
```

## Lab 2: เพิ่มเมธอดแสดงข้อมูล

เพิ่ม `displayInfo()` เพื่อพิมพ์ชื่อ คะแนน และเกรดในคำสั่งเดียว โดยเรียก `calculateGrade()` จากภายในคลาสเดียวกัน

หมายเหตุ: `StudentDemo` สร้าง `student2` และ `student3` ไว้ แต่โค้ดแก้ค่าและแสดงผลผ่าน `student1` ทั้งหมด จึงเป็นการเปลี่ยนข้อมูลของ Object เดิมซ้ำ หากต้องการใช้ 3 Object ให้เปลี่ยนชื่อตัวแปรให้ตรงกับ Object

## Lab 3: Constructor และ Encapsulation

- Attribute เป็น `private` คลาสอื่นแก้ค่าโดยตรงไม่ได้
- ใช้ Constructor กำหนดค่าตอนสร้าง Object

```java
Student student1 = new Student("Alice", 85);
student1.displayInfo();
```

`this.name = name;` หมายถึง นำค่าที่รับเข้ามา (`name`) ไปเก็บใน Attribute ของ Object (`this.name`)

ข้อควรระวัง: `calculateGrade()` ในแล็บนี้คืนค่า `"A"` สำหรับทุกคะแนนตั้งแต่ 50 ขึ้นไป เช่น Eye ได้ 70 คะแนนแต่แสดงเกรด A หากต้องการเกณฑ์เดียวกับแล็บ 1 ให้แก้ค่าที่คืนเป็น `A`, `B`, `C`, `D` ตามลำดับ

## Lab 4: ระบบบัญชีธนาคาร

คลาส `BankAccount` เก็บเลขที่บัญชี ชื่อบัญชี และยอดเงิน

| เมธอด | หน้าที่ |
|---|---|
| `deposit(amount)` | ฝากเงิน |
| `withdraw(amount)` | ถอนเงิน ถ้ายอดไม่พอจะแจ้ง "ยอดเงินไม่เพียงพอ" |
| `getBalance()` | ดูยอดเงินคงเหลือ |
| `getAccountName()` | ดูชื่อบัญชี |
| `getAccountId()` | ดูเลขที่บัญชี |

โปรแกรมตัวอย่างสร้าง 3 บัญชี

| บัญชี | ยอดเริ่มต้น | รายการ | ยอดคงเหลือ |
|---|---|---|---|
| อาย | 1,000 | ฝาก 500 | 1,500 |
| อาย2 | 500 | ถอน 200 | 300 |
| อาย3 | 2,000 | ฝาก 1,000 แล้วพยายามถอน 5,000 (ไม่สำเร็จ) | 3,000 |

## แนวทางพัฒนาต่อ

- ตรวจสอบว่าจำนวนเงินฝากและถอนต้องมากกว่า 0 (ตอนนี้ใส่ค่าติดลบได้)
- ตรวจสอบว่าคะแนนอยู่ระหว่าง 0 ถึง 100
- เพิ่ม `.gitignore` ใส่ `*.class` เพื่อไม่ให้อัปโหลดไฟล์ที่คอมไพล์แล้วขึ้น GitHub
=======

แล็บ 2 และ 3 ให้เปลี่ยนเลข lab1 เป็น lab2 หรือ lab3 ส่วนแล็บ 4 ใช้

bash
javac -encoding UTF-8 lab4/*.java
java lab4.BankAccountDemo

หากภาษาไทยแสดงเป็นตัวอักษรแปลก ๆ บน Windows ให้พิมพ์ chcp 65001 แล้วรันด้วย java -Dstdout.encoding=UTF-8 lab4.BankAccountDemo

Lab 1: Class และ Object

สร้างคลาส Student ที่มี name และ score พร้อมเมธอด calculateGrade() สำหรับตัดเกรด

java
Student student1 = new Student();
student1.name = "Alice";
student1.score = 85;

เกณฑ์การตัดเกรด

คะแนน	เกรด
80 ขึ้นไป	A
70 ถึงน้อยกว่า 80	B
60 ถึงน้อยกว่า 70	C
50 ถึงน้อยกว่า 60	D
น้อยกว่า 50	F

ผลลัพธ์

Alice: A
Eye: B
Lab 2: เพิ่มเมธอดแสดงข้อมูล

เพิ่ม displayInfo() เพื่อพิมพ์ชื่อ คะแนน และเกรดในคำสั่งเดียว โดยเรียก calculateGrade() จากภายในคลาสเดียวกัน

หมายเหตุ: StudentDemo สร้าง student2 และ student3 ไว้ แต่โค้ดแก้ค่าและแสดงผลผ่าน student1 ทั้งหมด จึงเป็นการเปลี่ยนข้อมูลของ Object เดิมซ้ำ หากต้องการใช้ 3 Object ให้เปลี่ยนชื่อตัวแปรให้ตรงกับ Object

Lab 3: Constructor และ Encapsulation
Attribute เป็น private คลาสอื่นแก้ค่าโดยตรงไม่ได้
ใช้ Constructor กำหนดค่าตอนสร้าง Object
java
Student student1 = new Student("Alice", 85);
student1.displayInfo();

this.name = name; หมายถึง นำค่าที่รับเข้ามา (name) ไปเก็บใน Attribute ของ Object (this.name)

ข้อควรระวัง: calculateGrade() ในแล็บนี้คืนค่า "A" สำหรับทุกคะแนนตั้งแต่ 50 ขึ้นไป เช่น Eye ได้ 70 คะแนนแต่แสดงเกรด A หากต้องการเกณฑ์เดียวกับแล็บ 1 ให้แก้ค่าที่คืนเป็น A, B, C, D ตามลำดับ

Lab 4: ระบบบัญชีธนาคาร

คลาส BankAccount เก็บเลขที่บัญชี ชื่อบัญชี และยอดเงิน

เมธอด	หน้าที่
deposit(amount)	ฝากเงิน
withdraw(amount)	ถอนเงิน ถ้ายอดไม่พอจะแจ้ง "ยอดเงินไม่เพียงพอ"
getBalance()	ดูยอดเงินคงเหลือ
getAccountName()	ดูชื่อบัญชี
getAccountId()	ดูเลขที่บัญชี

โปรแกรมตัวอย่างสร้าง 3 บัญชี

บัญชี	ยอดเริ่มต้น	รายการ	ยอดคงเหลือ
อาย	1,000	ฝาก 500	1,500
อาย2	500	ถอน 200	300
อาย3	2,000	ฝาก 1,000 แล้วพยายามถอน 5,000 (ไม่สำเร็จ)	3,000
แนวทางพัฒนาต่อ
ตรวจสอบว่าจำนวนเงินฝากและถอนต้องมากกว่า 0 (ตอนนี้ใส่ค่าติดลบได้)
ตรวจสอบว่าคะแนนอยู่ระหว่าง 0 ถึง 100
เพิ่ม .gitignore ใส่ *.class เพื่อไม่ให้อัปโหลดไฟล์ที่คอมไพล์แล้วขึ้น GitHub
>>>>>>> 059c45383280e03718c5521c77ae664e2a72dabd
