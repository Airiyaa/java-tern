# 启动Nacos服务器脚本

Write-Host "正在启动Nacos服务器..." -ForegroundColor Green

# 设置工作目录
$nacosDir = "c:\Users\hz\Desktop\JAVA期末课设\nacos\nacos-server-2.4.1\nacos"
Set-Location $nacosDir

# 启动Nacos
Write-Host "Nacos目录: $nacosDir" -ForegroundColor Yellow
Write-Host "执行启动命令..." -ForegroundColor Yellow

# 使用Java直接启动
$env:MODE = "standalone"
Start-Process java -ArgumentList @(
    "-Xms512m",
    "-Xmx512m", 
    "-Xmn256m",
    "-Dnacos.standalone=true",
    "-jar",
    "$nacosDir\target\nacos-server.jar"
) -NoNewWindow -PassThru

Write-Host ""
Write-Host "Nacos正在后台启动中..." -ForegroundColor Green
Write-Host "请等待约30秒,然后访问: http://localhost:8848/nacos" -ForegroundColor Cyan
Write-Host "默认账号密码: nacos / nacos" -ForegroundColor Cyan
Write-Host ""
Write-Host "按任意键继续..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
