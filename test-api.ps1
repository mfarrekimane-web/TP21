$ErrorActionPreference='Stop'
$c=Invoke-RestMethod -Method Post -Uri 'http://localhost:8081/api/clients' -ContentType 'application/json' -Body (@{nom='Salma';age=22}|ConvertTo-Json)
$v=Invoke-RestMethod -Method Post -Uri 'http://localhost:8082/api/cars' -ContentType 'application/json' -Body (@{marque='Toyota';modele='Yaris';clientId=$c.id}|ConvertTo-Json)
if($v.client.id -ne $c.id -or $v.client.nom -ne 'Salma'){throw 'Enrichissement incorrect'}
$v|ConvertTo-Json -Depth 5
Write-Host 'OK : voiture enrichie avec WebClient'