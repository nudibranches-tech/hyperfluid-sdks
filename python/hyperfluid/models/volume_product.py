# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeProduct(StrEnum):
    """A product whose volumes the catalogue places. The wire form is the variant
    name (PascalCase, no `rename_all`)."""

    CONTAINER_APP = "ContainerApp"
    CONTAINER_APP_SHARED = "ContainerAppShared"
    MANAGED_POSTGRE_SQL = "ManagedPostgreSQL"
    KAFKA = "Kafka"
    TRINO = "Trino"
    COMPUTE_DOCK_HOME = "ComputeDockHome"
    NEXTFLOW_WORK = "NextflowWork"
    VIRTUAL_MACHINE = "VirtualMachine"
    DEV_WORKSTATION = "DevWorkstation"
    DEV_WORKSTATION_OCI = "DevWorkstationOci"
    CI_RUNNER = "CiRunner"
    VIRTUAL_MACHINE_VOLUME = "VirtualMachineVolume"
    CODE_SESSION = "CodeSession"


VolumeProductLiteral: t.TypeAlias = t.Literal[
    "ContainerApp",
    "ContainerAppShared",
    "ManagedPostgreSQL",
    "Kafka",
    "Trino",
    "ComputeDockHome",
    "NextflowWork",
    "VirtualMachine",
    "DevWorkstation",
    "DevWorkstationOci",
    "CiRunner",
    "VirtualMachineVolume",
    "CodeSession",
]
"""The values of :class:`VolumeProduct`, which arguments take as plain strings too."""
