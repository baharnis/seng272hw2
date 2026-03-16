# ISO/IEC 25010 Software Quality Evaluation Tool

Bu proje, ISO/IEC 25010 ve 25023 standartlarını temel alarak yazılım kalite değerlendirmesi yapar.

## ISO/IEC 25023 Metric Reference Table

| ISO 25010 Characteristic | ISO 25023 Metric Name | Direction | Unit | Formula Summary |
| :--- | :--- | :--- | :--- | :--- |
| **Functional Suitability** | Functional Completeness Ratio | Higher | % | Implemented / Planned * 100 |
| | Functional Correctness Ratio | Higher | % | Correct-output tests / Total tests * 100 |
| **Reliability** | Availability Ratio | Higher | % | Uptime / (Uptime + Downtime) * 100 |
| | Defect Density | Lower | defect/KLOC | Defects found / 1000 LOC |
| **Performance Efficiency**| Response Time | Lower | ms | Average end-to-end response time |
| | CPU Utilisation Ratio | Lower | % | CPU used / Total CPU * 100 |
| **Usability** | Task Completion Rate | Higher | % | Completed tasks / Total attempted * 100 |
| | User Error Rate | Lower | % | Error operations / Total operations * 100 |
| **Security** | Security Test Coverage | Higher | % | Passed security tests / Total tests * 100 |
| | Vulnerability Count | Lower | count | Number of detected vulnerabilities |
| **Maintainability** | Test Coverage Ratio | Higher | % | Tested LOC / Total LOC * 100 |
| | Cyclomatic Complexity | Lower | score | Average cyclomatic complexity per module |

## Score Calculation
Sistemde kullanılan puanlama formülleri şunlardır:

- [cite_start]**Higher is better:** `1 + (measuredValue - minValue) / (maxValue - minValue) * 4` [cite: 38]
- [cite_start]**Lower is better:** `5 - (measuredValue - minValue) / (maxValue - minValue) * 4` [cite: 40]

[cite_start]*Tüm puanlar 1 ile 5 arasında sınırlanmış ve en yakın 0.5 değerine yuvarlanmıştır.* [cite: 42, 43]