# this file is @generated
import typing as t

from ..serialization import StrEnum


class DiskApplyMode(StrEnum):
    """When a disk change reaches the guest."""

    RESTART = "restart"
    NOW = "now"


DiskApplyModeLiteral: t.TypeAlias = t.Literal["restart", "now"]
"""The values of :class:`DiskApplyMode`, which arguments take as plain strings too."""
