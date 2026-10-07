# this file is @generated
import typing as t

from ..serialization import StrEnum


class BackupTargetInstance(StrEnum):
    """The values of `BackupTargetInstance`; others are kept as received."""

    PRIMARY = "primary"
    PREFER_STANDBY = "preferStandby"


BackupTargetInstanceLiteral: t.TypeAlias = t.Literal["primary", "preferStandby"]
"""The values of :class:`BackupTargetInstance`, which arguments take as plain strings too."""
