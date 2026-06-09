# Student Management System Upgrade

## Need
寫一個登入,註冊,忘記密碼的功能
只有用戶成功登入之後先可以進入Student Management System
## Analyze
### Login
輸入: 用戶名, 密碼, 驗證碼
#### Login UI
"Welcome to the Student Management System"
"Please select the operation 1: login 2: sign up 3: forgot passworf"
### Login Verification Requirements
用戶名未註冊,直接結束方法,并提示用戶未註冊
判斷驗證碼是否正確,如不正確,重新輸入
判斷用戶名和密碼是否正確有三次機會
### Verification Code
驗證碼長度為5
由四位大小寫字母和一位數字組成
#### users object
user name, password, id number, phone number
### Sign Up
#### user name
用戶名唯一
長度在3-15之間
只能是字母加數字組合,但不能純數字
#### password
密碼輸入兩次,兩次一至後可以進行註冊
#### id number
長度8位
不能以0開頭
頭7位必須都是數字,最後一位必須是大寫字母
#### phone number
長度為8
不能以0開頭
必需是數字
### Forgot Password
輸入用戶名判斷是否存在
輸入id number和phone number都對先可以重新改密碼
* 如一至: 提示輸入新密碼,進行修改
* 如不一至: 提示帳號信息錯誤,修改失敗



