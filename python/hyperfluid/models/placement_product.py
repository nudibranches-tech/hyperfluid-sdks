# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlacementProduct(StrEnum):
    """A product whose workloads are placed. The wire form is the variant name
    (PascalCase, no `rename_all`), like `VolumeProduct`."""

    VIRTUAL_MACHINE = "VirtualMachine"
    DEV_WORKSTATION = "DevWorkstation"
    CONTAINER_APP = "ContainerApp"
    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    CODE_SESSION = "CodeSession"


PlacementProductLiteral: t.TypeAlias = t.Literal[
    "VirtualMachine",
    "DevWorkstation",
    "ContainerApp",
    "ManagedPostgreSQL",
    "CodeSession",
]
"""The values of :class:`PlacementProduct`, which arguments take as plain strings too."""
