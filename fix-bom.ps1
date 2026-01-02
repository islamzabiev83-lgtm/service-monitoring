# Исправление кодировки всех Java файлов
Get-ChildItem -Path "src" -Filter "*.java" -Recurse | ForEach-Object {
    $content = Get-Content $_.FullName -Raw
    # Удаляем BOM если есть
    if ($content.StartsWith([char]0xFEFF)) {
        $content = $content.Substring(1)
        [System.IO.File]::WriteAllText($_.FullName, $content, [System.Text.UTF8Encoding]::new($false))
        Write-Host "Исправлен: $($_.Name)"
    }
}
Write-Host "Готово! Теперь выполните: mvn clean package"
