<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=12,14,18,24&height=230&section=header&text=ATM%20System&fontSize=75&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Java%20%7C%20OOP%20%7C%20Inheritance%20%7C%20Exception%20Handling&descAlignY=60&descSize=20" width="100%" />

<a href="https://git.io/typing-svg">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=24&duration=3000&pause=800&color=00E5FF&center=true&vCenter=true&multiline=false&width=700&height=60&lines=%F0%9F%8F%A7+Konsol+ATM+Simulyasiyas%C4%B1;%F0%9F%94%90+PIN+il%C9%99+t%C9%99hl%C3%BCk%C9%99siz+giri%C5%9F;%F0%9F%92%B8+Pul+%C3%A7%C4%B1xar+%7C+%F0%9F%92%B0+Pul+yat%C4%B1r;%E2%9C%A8+T%C9%99miz+OOP+arxitekturas%C4%B1" alt="Typing SVG" />
</a>

<br/>

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/OOP-Inheritance-8A2BE2?style=for-the-badge&logo=hackthebox&logoColor=white)
![Console](https://img.shields.io/badge/App-Console-00C853?style=for-the-badge&logo=windowsterminal&logoColor=white)
![Status](https://img.shields.io/badge/Status-Active-00E5FF?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-FF4081?style=for-the-badge)

<br/>

<img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%">

</div>

## 📖 Layihə haqqında

> **ATM System** — Java dilində yazılmış sadə, lakin düzgün qurulmuş **konsol ATM simulyasiyasıdır**.
> Layihə **OOP (varislik / inheritance)**, **encapsulation** və **exception handling** anlayışlarını praktik şəkildə göstərir.

<div align="center">

| 🔐 Təhlükəsizlik | 💸 Əməliyyat | 🧱 Arxitektura | 🛡️ Xəta idarəsi |
|:---:|:---:|:---:|:---:|
| PIN yoxlaması | Çıxarma / Yatırma | 3 səviyyəli varislik | `try / catch` |

</div>

<img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%">

## ✨ Xüsusiyyətlər

- 🔐 **PIN doğrulama** — səhv PIN daxil edildikdə proqram dayanır
- 👤 **İstifadəçi məlumatları** — ad, soyad və balans göstərilir
- 💸 **Pul çıxarmaq** — balansdan artıq məbləğ çıxarmaq olmaz
- 💰 **Pul yatırmaq** — yalnız müsbət məbləğ qəbul olunur
- 🛡️ **Xəta idarəsi** — `IllegalArgumentException` və `IllegalStateException`
- 🧬 **Varislik zənciri** — hər sinif əvvəlkinin üzərinə yeni funksiya əlavə edir
- 🌈 **Yeni Java sintaksisi** — `switch` ifadəsi (`->`) istifadə olunub

<img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%">

## 🧬 Sinif Diaqramı

```mermaid
classDiagram
    direction TB

    class AtmSystem {
        -String name
        -String surname
        -int pin = 4321
        -double balance
        +AtmSystem(name, surname, balance)
        +checkPin(int input) boolean
        +getName() String
        +setName(String name)
        +getSurname() String
        +setSurname(String surname)
        +getBalance() double
        +setBalance(double balance)
    }

    class CustomerForDepozit {
        +CustomerForDepozit(name, surname, balance)
        +deposit(double amount)
        +toString() String
    }

    class CustomerForWithdraw {
        +CustomerForWithdraw(name, surname, balance)
        +withdraw(double amount)
        +toString() String
    }

    class Main {
        +main(String[] args)$
    }

    AtmSystem <|-- CustomerForDepozit : extends
    CustomerForDepozit <|-- CustomerForWithdraw : extends
    Main ..> CustomerForWithdraw : uses
```

## 🔄 İş Axını

```mermaid
flowchart TD
    A([🚀 Start]) --> B[/👤 Ad və Soyad göstərilir/]
    B --> C[/🔑 PIN daxil et/]
    C --> D{PIN düzgündür?}
    D -- ❌ Xeyr --> E([⛔ PIN düzgün deyil - Çıxış])
    D -- ✅ Bəli --> F[💳 Balans göstərilir]
    F --> G{Seçim}
    G -- 1 --> H[/💸 Məbləği daxil et/]
    G -- 2 --> I[/💰 Məbləği daxil et/]
    G -- Digər --> J([⚠️ Yanlış seçim])
    H --> K{Məbləğ > 0 və ≤ balans?}
    K -- ❌ --> L[🛡️ Xəta mesajı]
    K -- ✅ --> M[Balans azalır]
    I --> N{Məbləğ > 0?}
    N -- ❌ --> L
    N -- ✅ --> O[Balans artır]
    M --> P([🎉 Yeni balans])
    O --> P

    style A fill:#00C853,color:#fff,stroke:none
    style E fill:#FF1744,color:#fff,stroke:none
    style J fill:#FF9100,color:#fff,stroke:none
    style P fill:#00B8D4,color:#fff,stroke:none
    style L fill:#FF1744,color:#fff,stroke:none
```

<img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%">

## 📁 Layihənin Strukturu

```text
📦 ATM-System
 ┣ 📜 Main.java                  ← Giriş nöqtəsi (menyu və istifadəçi interfeysi)
 ┣ 📜 AtmSystem.java             ← Əsas sinif (məlumatlar + PIN yoxlaması)
 ┣ 📜 CustomerForDepozit.java    ← AtmSystem + deposit()
 ┗ 📜 CustomerForWithdraw.java   ← CustomerForDepozit + withdraw()
```

<details>
<summary><b>🔍 Hər sinfin məsuliyyəti (açmaq üçün kliklə)</b></summary>

<br/>

| Sinif | Rolu | Əsas metodlar |
|:--|:--|:--|
| 🏛️ **`AtmSystem`** | Əsas (base) sinif | `checkPin()`, getter / setter |
| 💰 **`CustomerForDepozit`** | Pul yatırma funksiyası | `deposit()` |
| 💸 **`CustomerForWithdraw`** | Pul çıxarma funksiyası | `withdraw()` |
| 🎮 **`Main`** | İstifadəçi ilə ünsiyyət | `main()` |

</details>

## 🚀 Necə işə salmaq olar?

**1️⃣ Layihəni klonla**

```bash
git clone https://github.com/istifadeci-adi/ATM-System.git
cd ATM-System
```

**2️⃣ Kompilyasiya et**

```bash
javac *.java
```

**3️⃣ İşə sal**

```bash
java Main
```

> 💡 **Tələb:** JDK 14 və ya daha yeni versiya (`switch` ifadəsində `->` işlətdiyi üçün).

<img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%">

## 🖥️ Nümunə İş Axını

<table>
<tr>
<td width="50%">

**✅ Uğurlu çıxarış**

```text
Ad: Xalid
Soyad: Shikhverdiyev
PIN daxil edin: 4321
Balans: 30.0 AZN
1 - Pul çıxarmaq
2 - Pul yatırmaq
Seçim: 1
Çıxarılacaq məbləğ: 10
Pul çıxarıldı
Yeni balans: 20.0 AZN
```

</td>
<td width="50%">

**❌ Xətalı hallar**

```text
PIN daxil edin: 1111
PIN düzgün deyil
```

```text
Seçim: 1
Çıxarılacaq məbləğ: 500
Hesabda kifayət qədər
məbləğ yoxdur
```

</td>
</tr>
</table>

## 🧪 Test Ssenariləri

| # | Ssenari | Gözlənilən nəticə | Status |
|:-:|:--|:--|:-:|
| 1 | Düzgün PIN (`4321`) | Balans göstərilir | ✅ |
| 2 | Səhv PIN | `PIN düzgün deyil` | ✅ |
| 3 | Balansdan çox məbləğ çıxarmaq | `IllegalStateException` mesajı | ✅ |
| 4 | Mənfi və ya `0` məbləğ | `IllegalArgumentException` mesajı | ✅ |
| 5 | Yanlış menyu seçimi | `Yanlış seçim` | ✅ |
| 6 | Uğurlu yatırma | Balans artır | ✅ |

## 🎯 Nələr öyrənilir?

<div align="center">

![Inheritance](https://img.shields.io/badge/-Inheritance-6200EA?style=flat-square&logo=java&logoColor=white)
![Encapsulation](https://img.shields.io/badge/-Encapsulation-00BFA5?style=flat-square&logo=java&logoColor=white)
![Polymorphism](https://img.shields.io/badge/-Method%20Overriding-FF6D00?style=flat-square&logo=java&logoColor=white)
![Exceptions](https://img.shields.io/badge/-Exception%20Handling-D50000?style=flat-square&logo=java&logoColor=white)
![Scanner](https://img.shields.io/badge/-Scanner%20Input-2962FF?style=flat-square&logo=java&logoColor=white)
![Switch](https://img.shields.io/badge/-Switch%20Expression-C51162?style=flat-square&logo=java&logoColor=white)

</div>

## 🔮 Gələcək Planlar

- [x] PIN yoxlaması
- [x] Pul çıxarma və yatırma
- [x] Exception ilə xəta idarəsi
- [ ] 🔁 Bir neçə əməliyyat üçün menyu dövrü (`while`)
- [ ] 🔒 PIN üçün 3 cəhd limiti
- [ ] 📜 Əməliyyat tarixçəsi
- [ ] 👥 Bir neçə istifadəçi və kart sistemi
- [ ] 💾 Məlumatların fayla / bazaya saxlanması
- [ ] ⚠️ `InputMismatchException` üçün qorunma (hərf daxil edildikdə)
- [ ] 🧪 JUnit testləri

## ⚠️ Qeyd

> Bu layihə **tədris məqsədlidir**. PIN kodu (`4321`) kodun içində sabit saxlanılır — real sistemlərdə belə etmək **təhlükəlidir**; PIN hash-lənməli və təhlükəsiz yerdə saxlanmalıdır.

<img src="https://user-images.githubusercontent.com/73097560/115834477-dbab4500-a447-11eb-908a-139a6edaec5c.gif" width="100%">

<div align="center">

### 👨‍💻 Müəllif

**Xalid Shikhverdiyev**

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)]([https://github.com/](https://github.com/XalidShikhverdiyev))
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)]([https://linkedin.com/](https://www.linkedin.com/in/xalid-shikhverdiyev-172284248/))

⭐ **Layihə xoşuna gəldisə, ulduz verməyi unutma!** ⭐

<img src="https://capsule-render.vercel.app/api?type=waving&color=gradient&customColorList=12,14,18,24&height=140&section=footer&animation=twinkling" width="100%" />

</div>
