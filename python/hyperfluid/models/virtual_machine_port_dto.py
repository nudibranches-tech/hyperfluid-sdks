# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_port_protocol import (
        VirtualMachinePortProtocol,
        VirtualMachinePortProtocolLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class VirtualMachinePortDto(BaseModel):
    """One port a virtual machine serves."""

    container_port: int
    """Port the guest listens on."""

    name: str
    """Name of the port, unique within the VM, e.g. `ssh`."""

    protocol: VirtualMachinePortProtocol | None = None


class _VirtualMachinePortDtoParamRequired(t.TypedDict):
    container_port: int
    """Port the guest listens on."""

    name: str
    """Name of the port, unique within the VM, e.g. `ssh`."""


class VirtualMachinePortDtoParam(_VirtualMachinePortDtoParamRequired, total=False):
    """The JSON of :class:`VirtualMachinePortDto` as a dict, keyed by its JSON names: methods take either."""

    protocol: VirtualMachinePortProtocol | VirtualMachinePortProtocolLiteral | None
