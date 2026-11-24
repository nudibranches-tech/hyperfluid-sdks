# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachineDiskState(StrEnum):
    """Where one attachment stands. Closed on the wire: the operator's status
    carries an open state, and a state this console does not know reads as
    `Waiting` (not settled) rather than failing the decode of the VM."""

    WAITING = "Waiting"
    REFUSED = "Refused"
    FAILED = "Failed"
    PENDING_START = "PendingStart"
    ATTACHING = "Attaching"
    ATTACHED = "Attached"
    PENDING_RESTART = "PendingRestart"
    DETACHING = "Detaching"


VirtualMachineDiskStateLiteral: t.TypeAlias = t.Literal[
    "Waiting",
    "Refused",
    "Failed",
    "PendingStart",
    "Attaching",
    "Attached",
    "PendingRestart",
    "Detaching",
]
"""The values of :class:`VirtualMachineDiskState`, which arguments take as plain strings too."""
