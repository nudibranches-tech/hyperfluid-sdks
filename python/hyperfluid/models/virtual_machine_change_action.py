# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachineChangeAction(StrEnum):
    """What a principal did to a virtual machine's configuration (ADR-0079)."""

    HARDWARE_STAGED = "hardware_staged"
    LAYOUT_STAGED = "layout_staged"
    RESTART_REQUESTED = "restart_requested"
    PENDING_CHANGES_DISCARDED = "pending_changes_discarded"
    ROOT_DISK_RELEASED = "root_disk_released"


VirtualMachineChangeActionLiteral: t.TypeAlias = t.Literal[
    "hardware_staged",
    "layout_staged",
    "restart_requested",
    "pending_changes_discarded",
    "root_disk_released",
]
"""The values of :class:`VirtualMachineChangeAction`, which arguments take as plain strings too."""
