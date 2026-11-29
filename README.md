# EMI & SIP Calculator (Java)

A small Java command-line tool for two common personal-finance calculations:

- **EMI**: monthly instalment, total payment and total interest for a loan
- **SIP**: amount invested, future value and estimated gains for a monthly investment

It uses only the Java standard library. There is also a [Python version](https://github.com/mohdamanfintech/emi-sip-calculator) of the same tool.

## Requirements

- Java 11 or newer (JDK)

## Usage

```bash
# Loan EMI: 5,00,000 at 9.5% a year for 5 years
java FinCalc.java emi 500000 9.5 5

# SIP: 5,000 a month at 12% expected return for 10 years
java FinCalc.java sip 5000 12 10
```

You can also compile it first:

```bash
javac FinCalc.java
java FinCalc emi 500000 9.5 5
```

### Example output

```
Monthly EMI    : 10,500.93
Total payment  : 630,055.84
Total interest : 130,055.84
```

```
Amount invested : 600,000.00
Future value    : 1,161,695.38
Estimated gains : 561,695.38
```

## How it works

**EMI**

```
EMI = P * r * (1 + r)^n / ((1 + r)^n - 1)
```

where `P` is the loan amount, `r` is the monthly interest rate (annual rate / 12 / 100) and `n` is the number of months.

**SIP** (instalment paid at the start of each month)

```
FV = P * (((1 + i)^n - 1) / i) * (1 + i)
```

where `P` is the monthly amount, `i` is the monthly rate and `n` is the number of months.

## Run the tests

```bash
javac FinCalc.java FinCalcTest.java
java FinCalcTest
```

## Project structure

```
FinCalc.java       calculators and command-line interface
FinCalcTest.java   tests (no external libraries)
```

## Notes

SIP results assume a constant return, which real investments do not give. This tool is for learning and rough planning, not financial advice.

## Ideas to extend

- Add a loan repayment schedule
- Switch the tests to JUnit and add a Maven build
- Build a simple GUI with Swing or JavaFX

## License

MIT. See the [LICENSE](LICENSE) file.
