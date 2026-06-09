# Student Management System

## Need

## Analyze
### Initial Menu
"----------Welcome to the Student Management System----------"
"1: Add Student"
"2: Delete Student"
"3: Modify Student"
"4: Query Student"
" Please enter your selection. "
### Student Object
id, name, age, home address
### Add Features
鍵盤輸入每一個學生信息并添加, 需要滿足以下需求:
* ID唯一
### Delete Function
鍵盤輸入要刪除的學生ID, 需要滿足以下需求:
* ID存在刪除
* ID不存在, 需要提示不存在, 并設回Initial Menu
### Modify Function
鍵盤輸入要修改的學生ID, 需要滿足以下需求:
* ID存在, 繼續輸入其他訊息
* ID不存在, 需要提示不存在, 并設回Initial Menu
### Query Function
打印所有的學生訊息, 需要滿足以下需求:
* 如果沒有學生訊息, 提示當前沒有學生訊息, 請添加後再查詢
* 如果有學生訊息, 需要按以下格式輸出:
ID       Name         Age        HomeAddress
s001     tom          18         TC
s002     peter        17         TM
s003     daniel       16         KL
s004     oscar        15         TW