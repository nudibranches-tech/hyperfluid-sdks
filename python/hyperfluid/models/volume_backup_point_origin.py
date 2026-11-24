# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupPointOrigin(StrEnum):
    """Why a restore point exists."""

    SCHEDULED = "Scheduled"
    MANUAL = "Manual"
    PRE_RESTORE = "PreRestore"
    FINAL = "Final"


VolumeBackupPointOriginLiteral: t.TypeAlias = t.Literal[
    "Scheduled", "Manual", "PreRestore", "Final"
]
"""The values of :class:`VolumeBackupPointOrigin`, which arguments take as plain strings too."""
