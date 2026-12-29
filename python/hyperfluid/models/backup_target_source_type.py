# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupTargetSourceType(StrEnum):
    """Where a backup target writes, as its creation named it."""

    INTERNAL = "internal"
    EXTERNAL = "external"
    PLATFORM = "platform"


BackupTargetSourceTypeLiteral: t.TypeAlias = t.Literal[
    "internal", "external", "platform"
]
"""The values of :class:`BackupTargetSourceType`, which arguments take as plain strings too."""
