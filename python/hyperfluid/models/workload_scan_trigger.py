# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkloadScanTrigger(StrEnum):
    """What triggered a scan."""

    FIRST_SIGHT = "first_sight"
    SCHEDULED = "scheduled"
    MANUAL = "manual"
    DB_UPDATE = "db_update"


WorkloadScanTriggerLiteral: t.TypeAlias = t.Literal[
    "first_sight", "scheduled", "manual", "db_update"
]
"""The values of :class:`WorkloadScanTrigger`, which arguments take as plain strings too."""
