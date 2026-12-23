$ErrorActionPreference = 'Stop'
# the MSI from the GitHub release; Chocolatey uninstalls it through Windows' own entry
Install-ChocolateyPackage -PackageName 'besttube' -FileType 'msi' `
  -Url64bit 'https://github.com/w3ritt/BestTube/releases/download/app-v3.0.1/BestTube-3.0.1.msi' `
  -Checksum64 '09dd32ee9c1d33298d99bb10f6cb4cf59c910b5138491ba6cfbe3e5d49cb2d27' -ChecksumType64 'sha256' `
  -SilentArgs '/qn /norestart' -ValidExitCodes @(0, 3010, 1641)
