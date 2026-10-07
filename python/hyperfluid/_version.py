from importlib.metadata import PackageNotFoundError, version

try:
    __version__ = version("hyperfluid")
except PackageNotFoundError:
    __version__ = "0+uninstalled"
