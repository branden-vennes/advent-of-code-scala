{
    inputs = {
        flake-utils.url = "github:numtide/flake-utils";
    };

    outputs = { nixpkgs, flake-utils, ... }:
    flake-utils.lib.eachDefaultSystem(system:
    let
        pkgs = import nixpkgs { inherit system; };

        lint = pkgs.writeShellScriptBin "lint" ''
            echo "formatting..."
            ./mill mill.scalalib.scalafmt/
            echo "fixing..."
            ./mill __.fix
        '';
    in {
        devShells.default = pkgs.mkShell {
            packages = [
                lint
            ];
        };
    });
}
