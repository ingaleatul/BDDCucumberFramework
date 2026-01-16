{ pkgs, ... }:
{
  # The nixpkgs channel to use.
  channel = "stable-23.11"; # or "unstable"

  # A list of packages to have available in the environment.
  packages = [
    pkgs.maven
    pkgs.jdk19
    pkgs.chromium
    pkgs.chromedriver
  ];

  # A set of environment variables to be available in the development shell.
  env = {};

  # The list of VS Code extensions to be installed in the editor.
  idx.extensions = [
    "vscjava.vscode-java-pack"
  ];

  # Specifies the actions to take when the workspace is created and started.
  idx.workspace = {
    # Runs when a workspace is first created.
    onCreate = {
    };
    # Runs every time the workspace is (re)started.
    onStart = {
    };
  };
}