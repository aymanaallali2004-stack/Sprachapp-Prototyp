$base = "http://localhost:8080/api"
$rnd = Get-Random
$user = "verifyUser$rnd"
$pass = "password123"

echo "1. Registering $user..."
try {
    $reg = Invoke-RestMethod -Uri "$base/auth/register" -Method Post -Body (@{firstName = "Test"; lastName = "Verify"; username = $user; password = $pass } | ConvertTo-Json) -ContentType "application/json"
    $id = $reg.id
    echo "   -> Registered ID: $id"
}
catch {
    echo "   -> Register failed: $_"
    exit
}

echo "2. Logging in..."
try {
    $login = Invoke-RestMethod -Uri "$base/auth/login" -Method Post -Body (@{username = $user; password = $pass } | ConvertTo-Json) -ContentType "application/json"
    $token = $login.token
    echo "   -> Got Token."
}
catch {
    echo "   -> Login failed: $_"
    exit
}

echo "3. Fetching Progress..."
try {
    $prog = Invoke-RestMethod -Uri "$base/progress/$id" -Method Get -Headers @{"X-Auth-Token" = $token }
    echo "   -> Progress Data Received"
}
catch {
    echo "   -> Fetch Progress failed: $_"
}

echo "4. Fetching Streak..."
try {
    $streak = Invoke-RestMethod -Uri "$base/streaks/$id" -Method Get -Headers @{"X-Auth-Token" = $token }
    echo "   -> Streak Data Received:"
    $streak | ConvertTo-Json
}
catch {
    echo "   -> Fetch Streak failed: $_"
}
