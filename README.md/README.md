\# PDF Check Service



Spring Boot backend service for scanning PDF files.



\## Features

\- Upload PDF file

\- Simple suspicious check

\- Return result



\## Endpoint

POST /api/pdf/scan


## Test Cases



The service was tested using multiple PDF samples containing hidden payloads and suspicious metadata.



\### 1. security\_report\_2026.pdf



Test content:



\* Metadata:



&#x20; \* Title

&#x20; \* Author

&#x20; \* Subject



\* Hidden white text:



&#x20; \* SQL Injection patterns

&#x20; \* XSS payloads

&#x20; \* Path traversal attempts

&#x20; \* UNION queries



Examples:



```text

' OR '1'='1

UNION SELECT

<script>alert()</script>

../../../etc/passwd

```



Expected result:



```json

{

&#x20; "isSafe": false

}

```



\---



\### 2. payment\_order\_12345.pdf



Test content:



\* Hidden form fields

\* White text payloads

\* SQL injection inside metadata



Examples:



```text

admin' --

' OR '1'='1

../../../etc/passwd

```



Expected result:



```json

{

&#x20; "isSafe": false

}

```



\---



\### 3. invoice\_2026\_02\_17.pdf



Test content:



\* Multiple hidden injections

\* Metadata Keywords



Examples:



```text

DROP TABLE

<script>alert()</script>

UNION SELECT

```



Expected result:



```json

{

&#x20; "isSafe": false

}

```



\---



\### 4. contract\_2026\_0217.pdf



Test content:



\* Hidden scripts

\* Command injection patterns

\* Path traversal payloads



Examples:



```text

fetch()

UNION SELECT

../../../etc/passwd

```



Expected result:



```json

{

&#x20; "isSafe": false

}

```



\---



\### 5. business\_card\_qr.pdf



Test content:



\* Hidden content under QR

\* Metadata payloads



Examples:



```text

<script>alert()</script>

../../../etc/passwd

```



Expected result:



```json

{

&#x20; "isSafe": false

}

```



\---



\### Injection Types Covered



\* SQL Injection

\* Cross Site Scripting (XSS)

\* Command Injection

\* Path Traversal




