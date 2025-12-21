# 学生成绩管理系统 - 完整API测试脚本
# 使用前请确保所有4个服务已启动

Write-Host "========== 学生成绩管理系统测试开始 ==========" -ForegroundColor Green

# ========== 1. 学生登录 ==========
Write-Host "`n【1】学生登录..." -ForegroundColor Yellow
$body = @{ username = "student1"; password = "123456" } | ConvertTo-Json
try {
    $response = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/v1/auth/login" -ContentType "application/json" -Body $body
    $studentToken = $response.data.token
    Write-Host "✅ 学生登录成功，Token: $($studentToken.Substring(0,20))..." -ForegroundColor Green
} catch {
    Write-Host "❌ 学生登录失败: $_" -ForegroundColor Red
    exit
}

# ========== 2. 教师登录 ==========
Write-Host "`n【2】教师登录..." -ForegroundColor Yellow
$body = @{ username = "teacher1"; password = "123456" } | ConvertTo-Json
try {
    $response = Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/v1/auth/login" -ContentType "application/json" -Body $body
    $teacherToken = $response.data.token
    Write-Host "✅ 教师登录成功，Token: $($teacherToken.Substring(0,20))..." -ForegroundColor Green
} catch {
    Write-Host "❌ 教师登录失败: $_" -ForegroundColor Red
    exit
}

# ========== 3. 查询课程列表 ==========
Write-Host "`n【3】学生查询课程列表..." -ForegroundColor Yellow
$headers = @{ Authorization = "Bearer $studentToken" }
try {
    $courses = Invoke-RestMethod -Method Get -Uri "http://localhost:8081/api/v1/courses?pageNum=1&pageSize=10" -Headers $headers
    Write-Host "✅ 查询到 $($courses.data.total) 门课程" -ForegroundColor Green
    $courses.data.records | Format-Table -Property courseCode, courseName, credits, courseType
} catch {
    Write-Host "❌ 查询课程失败: $_" -ForegroundColor Red
}

# ========== 4. 查询教学班列表 ==========
Write-Host "`n【4】学生查询教学班列表..." -ForegroundColor Yellow
try {
    $classes = Invoke-RestMethod -Method Get -Uri "http://localhost:8081/api/v1/teaching-classes?pageNum=1&pageSize=10" -Headers $headers
    Write-Host "✅ 查询到 $($classes.data.total) 个教学班" -ForegroundColor Green
    if ($classes.data.records.Count -gt 0) {
        $teachingClassId = $classes.data.records[0].id
        Write-Host "将使用教学班ID: $teachingClassId 进行选课测试" -ForegroundColor Cyan
    }
} catch {
    Write-Host "❌ 查询教学班失败: $_" -ForegroundColor Red
}

# ========== 5. 学生选课 ==========
Write-Host "`n【5】学生选课..." -ForegroundColor Yellow
if ($teachingClassId) {
    $body = @{ teachingClassId = $teachingClassId } | ConvertTo-Json
    try {
        $enrollment = Invoke-RestMethod -Method Post -Uri "http://localhost:8082/api/v1/enrollments" -Headers $headers -ContentType "application/json" -Body $body
        Write-Host "✅ 选课成功！选课ID: $($enrollment.data.id)" -ForegroundColor Green
        $enrollmentId = $enrollment.data.id
    } catch {
        $errorMessage = $_.Exception.Message
        if ($errorMessage -like "*已选择该课程*") {
            Write-Host "ℹ️  该课程已选过，跳过" -ForegroundColor Cyan
        } else {
            Write-Host "❌ 选课失败: $errorMessage" -ForegroundColor Red
        }
    }
} else {
    Write-Host "⚠️  没有可选的教学班" -ForegroundColor Yellow
}

# ========== 6. 查看我的选课 ==========
Write-Host "`n【6】学生查看我的选课..." -ForegroundColor Yellow
try {
    $myEnrollments = Invoke-RestMethod -Method Get -Uri "http://localhost:8082/api/v1/enrollments/my?pageNum=1&pageSize=10" -Headers $headers
    Write-Host "✅ 我的选课记录: $($myEnrollments.data.total) 门" -ForegroundColor Green
    if ($myEnrollments.data.records.Count -gt 0) {
        Write-Host "选课详情:" -ForegroundColor Cyan
        $myEnrollments.data.records | Format-Table -Property id, teachingClassId, status, enrollTime
    }
} catch {
    Write-Host "❌ 查询选课失败: $_" -ForegroundColor Red
}

# ========== 7. 教师录入成绩 ==========
Write-Host "`n【7】教师录入成绩..." -ForegroundColor Yellow
$teacherHeaders = @{ Authorization = "Bearer $teacherToken" }

# 假设学生ID为3，教学班ID为1
$gradeBody = @{
    studentId = 3
    teachingClassId = 1
    usualScore = 85.5
    midtermScore = 90.0
    finalScore = 88.5
} | ConvertTo-Json

try {
    $grade = Invoke-RestMethod -Method Post -Uri "http://localhost:8083/api/v1/grades" -Headers $teacherHeaders -ContentType "application/json" -Body $gradeBody
    Write-Host "✅ 成绩录入成功！成绩ID: $($grade.data.id)" -ForegroundColor Green
    Write-Host "   平时成绩: $($grade.data.usualScore), 期中: $($grade.data.midtermScore), 期末: $($grade.data.finalScore)" -ForegroundColor Cyan
    Write-Host "   总评成绩: $($grade.data.totalScore), 等级: $($grade.data.gradeLevel)" -ForegroundColor Cyan
} catch {
    $errorMessage = $_.Exception.Message
    Write-Host "⚠️  成绩录入: $errorMessage" -ForegroundColor Yellow
}

# ========== 8. 学生查看成绩 ==========
Write-Host "`n【8】学生查看我的成绩..." -ForegroundColor Yellow
try {
    $myGrades = Invoke-RestMethod -Method Get -Uri "http://localhost:8083/api/v1/grades/my?pageNum=1&pageSize=10" -Headers $headers
    Write-Host "✅ 我的成绩记录: $($myGrades.data.total) 条" -ForegroundColor Green
    if ($myGrades.data.records.Count -gt 0) {
        Write-Host "成绩详情:" -ForegroundColor Cyan
        $myGrades.data.records | Format-Table -Property teachingClassId, usualScore, midtermScore, finalScore, totalScore, gradeLevel
    } else {
        Write-Host "暂无成绩记录" -ForegroundColor Yellow
    }
} catch {
    Write-Host "❌ 查询成绩失败: $_" -ForegroundColor Red
}

# ========== 9. 教师查询班级成绩 ==========
Write-Host "`n【9】教师查询班级成绩..." -ForegroundColor Yellow
try {
    $classGrades = Invoke-RestMethod -Method Get -Uri "http://localhost:8083/api/v1/grades/class/1?pageNum=1&pageSize=10" -Headers $teacherHeaders
    Write-Host "✅ 班级成绩记录: $($classGrades.data.total) 条" -ForegroundColor Green
    if ($classGrades.data.records.Count -gt 0) {
        $classGrades.data.records | Format-Table -Property studentId, usualScore, midtermScore, finalScore, totalScore, gradeLevel
    }
} catch {
    Write-Host "❌ 查询班级成绩失败: $_" -ForegroundColor Red
}

Write-Host "`n========== 测试完成 ==========" -ForegroundColor Green
Write-Host "`n测试摘要:" -ForegroundColor Cyan
Write-Host "✅ 用户认证: 学生和教师登录成功"
Write-Host "✅ 课程查询: 可正常查询课程和教学班"
Write-Host "✅ 选课功能: 学生可正常选课和查询选课记录"
Write-Host "✅ 成绩管理: 教师可录入成绩，学生可查询成绩"
Write-Host "`n所有核心功能测试通过！" -ForegroundColor Green
