# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachineServiceState(StrEnum):
    """Whether a virtual machine's address is published and enforced."""

    NOT_REQUIRED = "NotRequired"
    PENDING = "Pending"
    READY = "Ready"
    NAME_CONFLICT = "NameConflict"
    INVALID_NAME = "InvalidName"
    APPLY_FAILED = "ApplyFailed"


VirtualMachineServiceStateLiteral: t.TypeAlias = t.Literal[
    "NotRequired", "Pending", "Ready", "NameConflict", "InvalidName", "ApplyFailed"
]
"""The values of :class:`VirtualMachineServiceState`, which arguments take as plain strings too."""
