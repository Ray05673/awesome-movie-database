
$ErrorActionPreference = "Stop"

Write-Host "Starting MariaDB in Kali Linux..."

wsl -d kali-linux -- sudo service mariadb start

if ($LASTEXITCODE -ne 0) {
    Write-Host "Could not start MariaDB."
    exit 1
}

# Load TMDB API key from Windows environment variables
$env:TMDB_API_KEY = [Environment]::GetEnvironmentVariable("TMDB_API_KEY", "User")

# Check that the API key loaded
if (-not $env:TMDB_API_KEY) {
    Write-Host "TMDB API key is missing!" -ForegroundColor Red
    exit
}

Write-Host "Getting Kali Linux IP address..."

$kaliIP = (wsl -d kali-linux hostname -I).Trim().Split(" ")[0]

if (-not $kaliIP) {
    Write-Host "Could not find Kali Linux IP."
    exit 1
}

$env:DB_URL = "jdbc:mariadb://${kaliIP}:3306/AwesomeMovieDatabase"
Write-Host "Kali IP: $kaliIP"
Write-Host "Database URL: $env:DB_URL"
$env:DB_USERNAME = "movie"

Write-Host "Enter your MariaDB password:"
$securePassword = Read-Host -AsSecureString

$bstr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePassword)

try {
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($bstr)

    Write-Host "Starting Awesome Movie Database..."

    & .\mvnw.cmd spring-boot:run
}
finally {
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($bstr)
    Remove-Item Env:DB_PASSWORD -ErrorAction SilentlyContinue
}
