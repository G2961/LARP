#ifndef AppVersion
  #error AppVersion must be passed by the build workflow
#endif
#ifndef PackageRoot
  #error PackageRoot must be passed by the build workflow
#endif

[Setup]
AppId={{645FAEB1-C95A-426C-A716-EE69474034D4}
AppName=LARP
AppVersion={#AppVersion}
AppPublisher=LARP
AppPublisherURL=https://github.com/G2961/LARP
DefaultDirName={autopf}\LARP
DefaultGroupName=LARP
DisableProgramGroupPage=yes
OutputDir=..\dist
OutputBaseFilename=LARP-Setup
Compression=lzma2
SolidCompression=yes
WizardStyle=modern
PrivilegesRequired=admin
ArchitecturesAllowed=x64compatible
ArchitecturesInstallIn64BitMode=x64compatible
MinVersion=10.0
CloseApplications=yes
RestartApplications=no
UninstallDisplayIcon={app}\LARP.exe
SetupLogging=yes
#ifdef EnableSigning
SignTool=larp
SignedUninstaller=yes
#endif

[Languages]
Name: "russian"; MessagesFile: "compiler:Languages\Russian.isl"
Name: "english"; MessagesFile: "compiler:Default.isl"

[Tasks]
Name: "desktopicon"; Description: "{cm:CreateDesktopIcon}"; GroupDescription: "{cm:AdditionalIcons}"; Flags: unchecked

[Files]
Source: "service-maintenance.ps1"; DestDir: "{app}"; Flags: ignoreversion
Source: "{#PackageRoot}\*"; DestDir: "{app}"; Flags: ignoreversion recursesubdirs createallsubdirs

[Icons]
Name: "{autoprograms}\LARP"; Filename: "{app}\LARP.exe"; WorkingDir: "{app}"
Name: "{autodesktop}\LARP"; Filename: "{app}\LARP.exe"; WorkingDir: "{app}"; Tasks: desktopicon

[Run]
Filename: "{app}\LARP.exe"; Description: "{cm:LaunchProgram,LARP}"; Flags: nowait postinstall skipifsilent runasoriginaluser

[Code]
function MaintainService(ScriptPath, Action: String): Boolean;
var
  ResultCode: Integer;
begin
  Result := Exec(ExpandConstant('{sys}\WindowsPowerShell\v1.0\powershell.exe'),
    '-NoProfile -NonInteractive -ExecutionPolicy Bypass -File "' + ScriptPath + '" -Action ' + Action,
    '', SW_HIDE, ewWaitUntilTerminated, ResultCode) and (ResultCode = 0);
end;

function PrepareToInstall(var NeedsRestart: Boolean): String;
begin
  ExtractTemporaryFile('service-maintenance.ps1');
  if not MaintainService(ExpandConstant('{tmp}\service-maintenance.ps1'), 'Stop') then
    Result := 'Could not stop the LARP tunnel. Close LARP, disconnect the VPN and try again.'
  else
    Result := '';
end;

function InitializeUninstall(): Boolean;
begin
  Result := MaintainService(ExpandConstant('{app}\service-maintenance.ps1'), 'Remove');
  if not Result then
    MsgBox('Could not remove the LARP tunnel service. Close LARP and try again.', mbError, MB_OK);
end;
