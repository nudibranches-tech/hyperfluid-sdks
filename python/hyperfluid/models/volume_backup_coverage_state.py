# this file is @generated
import typing as t

from ..serialization import StrEnum


class VolumeBackupCoverageState(StrEnum):
    """The values of `VolumeBackupCoverageState`; others are kept as received."""

    COVERED = "Covered"
    UNCOVERED = "Uncovered"


VolumeBackupCoverageStateLiteral: t.TypeAlias = t.Literal["Covered", "Uncovered"]
"""The values of :class:`VolumeBackupCoverageState`, which arguments take as plain strings too."""
