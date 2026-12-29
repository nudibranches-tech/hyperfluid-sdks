# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScanTrigger(StrEnum):
    """What requested a scan."""

    PUSH = "push"
    SCHEDULED = "scheduled"
    MANUAL = "manual"


ScanTriggerLiteral: t.TypeAlias = t.Literal["push", "scheduled", "manual"]
"""The values of :class:`ScanTrigger`, which arguments take as plain strings too."""
