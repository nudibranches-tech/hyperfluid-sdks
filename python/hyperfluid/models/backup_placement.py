# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupPlacement(StrEnum):
    """Who chooses a database's backup target when `backupTarget` names none."""

    PLATFORM = "platform"


BackupPlacementLiteral: t.TypeAlias = t.Literal["platform"]
"""The values of :class:`BackupPlacement`, which arguments take as plain strings too."""
