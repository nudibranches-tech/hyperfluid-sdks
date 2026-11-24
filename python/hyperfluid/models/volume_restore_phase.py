# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeRestorePhase(StrEnum):
    """The values of `VolumeRestorePhase`; others are kept as received."""

    PENDING = "Pending"
    SAFETY_BACKUP = "SafetyBackup"
    RESTORING = "Restoring"
    DATABASE = "Database"
    BINDING = "Binding"
    VERIFYING = "Verifying"
    COMPLETED = "Completed"
    FAILED = "Failed"


VolumeRestorePhaseLiteral: t.TypeAlias = t.Literal[
    "Pending",
    "SafetyBackup",
    "Restoring",
    "Database",
    "Binding",
    "Verifying",
    "Completed",
    "Failed",
]
"""The values of :class:`VolumeRestorePhase`, which arguments take as plain strings too."""
