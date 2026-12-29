# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualMachineChangeAction(StrEnum):
    """What a principal did to a virtual machine's configuration."""

    HARDWARE_STAGED = "hardware_staged"
    LAYOUT_STAGED = "layout_staged"
    RESTART_REQUESTED = "restart_requested"
    PENDING_CHANGES_DISCARDED = "pending_changes_discarded"
    ROOT_DISK_RELEASED = "root_disk_released"
    DESKTOP_CHANNELS_OPTED_OUT = "desktop_channels_opted_out"


VirtualMachineChangeActionLiteral: t.TypeAlias = t.Literal[
    "hardware_staged",
    "layout_staged",
    "restart_requested",
    "pending_changes_discarded",
    "root_disk_released",
    "desktop_channels_opted_out",
]
"""The values of :class:`VirtualMachineChangeAction`, which arguments take as plain strings too."""
