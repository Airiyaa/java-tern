# 初始化新增微服务的数据库
# 使用方法: .\init-new-services-db.ps1

Write-Host "=====================================" -ForegroundColor Cyan
Write-Host "  初始化新增微服务数据库" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan
Write-Host ""

# MySQL 配置
$mysqlUser = "root"
$mysqlPassword = "root"
$mysqlPath = "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe"  # 根据实际情况修改

# 检查 MySQL 是否安装
if (-not (Test-Path $mysqlPath)) {
    Write-Host "MySQL 未找到，请修改脚本中的 mysqlPath 变量" -ForegroundColor Red
    Write-Host "或者手动执行 sql 目录下的以下文件:" -ForegroundColor Yellow
    Write-Host "  - sgm_log_init.sql" -ForegroundColor White
    Write-Host "  - sgm_notification_init.sql" -ForegroundColor White
    Write-Host "  - sgm_statistics_init.sql" -ForegroundColor White
    exit 1
}

# 切换到 sql 目录
cd "$PSScriptRoot\sql"

# 执行 SQL 脚本
$sqlFiles = @(
    "sgm_log_init.sql",
    "sgm_notification_init.sql",
    "sgm_statistics_init.sql"
)

foreach ($sqlFile in $sqlFiles) {
    Write-Host "正在执行 $sqlFile ..." -ForegroundColor Yellow
    
    try {
        & $mysqlPath -u $mysqlUser -p$mysqlPassword -e "source $sqlFile" 2>&1 | Out-Null
        Write-Host "✓ $sqlFile 执行成功" -ForegroundColor Green
    } catch {
        Write-Host "✗ $sqlFile 执行失败: $_" -ForegroundColor Red
    }
}

Write-Host "`n=====================================" -ForegroundColor Cyan
Write-Host "  数据库初始化完成!" -ForegroundColor Cyan
Write-Host "=====================================" -ForegroundColor Cyan

Write-Host "`n已创建以下数据库:" -ForegroundColor Yellow
Write-Host "  - sgm_log (日志服务)" -ForegroundColor White
Write-Host "  - sgm_notification (通知服务)" -ForegroundColor White
Write-Host "  - sgm_statistics (统计服务)" -ForegroundColor White

Write-Host "`n现在可以启动新增的微服务了！" -ForegroundColor Green
Write-Host ""
