# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachinePortProtocol(StrEnum):
    """L4 protocol of a VM port, mapping 1:1 to `ServicePort.protocol`."""

    TCP = "TCP"
    UDP = "UDP"


VirtualMachinePortProtocolLiteral: t.TypeAlias = t.Literal["TCP", "UDP"]
"""The values of :class:`VirtualMachinePortProtocol`, which arguments take as plain strings too."""
