The MyRestController has four endpoints a GET / that returns a greeting, a POST /say-hi-back that echos, a POST /email-address-valid that checks for @ and . in an email, and a POST /password-quality that scores a password it checks for length, character, variety, and symbols, and labels them Strong, Medium, or Weak.
| Endpoint | Consumes | Returns |
| --- | --- | --- |
| password-quality | Abcdef123!@# | Strong |
| password-quality | HelloWorld | Medium |
| password-quality | ab | Weak |
| email-address-valid | alan@ias.edu | Valid email address |
| email-address-invalid | alan@iasedu | Invalid email address |
| email-address-invalid | @.com | Invalid email address |
| email-address-invalid | alan@ias | Invalid email address |

