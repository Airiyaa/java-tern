# 快速重新编译并启动所有服务
# 用于在修改代码后快速重启

Write-Host "========== 开始重新编译所有服务 ==========" -ForegroundColor Green

$services = @("user-service", "course-service", "enrollment-service", "grade-service")

foreach ($service in $services) {
    Write-Host "`n【编译 $service】" -ForegroundColor Yellow
    cd $service
    mvn clean package -DskipTests
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ $service 编译成功" -ForegroundColor Green
    } else {
        Write-Host "❌ $service 编译失败" -ForegroundColor Red
        cd ..
        exit 1
    }
    cd ..
}

Write-Host "`n========== 所有服务编译完成 ==========" -ForegroundColor Green
Write-Host "`n请在4个独立的终端窗口中分别运行以下命令启动服务：" -ForegroundColor Cyan
Write-Host ""
Write-Host "窗口1 - 用户服务:" -ForegroundColor Yellow
Write-Host "cd user-service; java -jar target/user-service-0.0.1-SNAPSHOT.jar"
Write-Host ""
Write-Host "窗口2 - 课程服务:" -ForegroundColor Yellow
Write-Host "cd course-service; java -jar target/course-service-0.0.1-SNAPSHOT.jar"
Write-Host ""
Write-Host "窗口3 - 选课服务:" -ForegroundColor Yellow
Write-Host "cd enrollment-service; java -jar target/enrollment-service-0.0.1-SNAPSHOT.jar"
Write-Host ""
Write-Host "窗口4 - 成绩服务:" -ForegroundColor Yellow
Write-Host "cd grade-service; java -jar target/grade-service-0.0.1-SNAPSHOT.jar"
Write-Host ""
Write-Host "启动完成后，访问 Swagger 文档：" -ForegroundColor Cyan
Write-Host "http://localhost:8080/swagger-ui.html (用户服务)"
Write-Host "http://localhost:8081/swagger-ui.html (课程服务)"
Write-Host "http://localhost:8082/swagger-ui.html (选课服务)"
Write-Host "http://localhost:8083/swagger-ui.html (成绩服务)"
