# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_port_dto import VirtualMachinePortDto
    from .virtual_machine_service_state import VirtualMachineServiceState


@dataclasses.dataclass(kw_only=True)
class VirtualMachineNetworkResponse(BaseModel):
    """The network surface of a virtual machine."""

    ports: list[VirtualMachinePortDto]
    """The ports the VM declares. Empty means none is declared: nothing in the
    environment is promised to reach the VM."""

    service_state: VirtualMachineServiceState

    cluster_ip: str | None = None
    """ClusterIP of the Service, once it is applied."""

    service_host: str | None = None
    """In-cluster DNS name of the Service, stable across restarts. Absent until
    the operator has reported it."""

    service_name: str | None = None
    """Name of the ClusterIP Service in front of the VM (`vm-<name>`); absent
    when the VM name is too long to name one."""
