# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamRunTrigger(StrEnum):
    """The values of `RedTeamRunTrigger`; others are kept as received."""

    MANUAL = "manual"
    SCHEDULE = "schedule"
    RETEST = "retest"
    API = "api"


RedTeamRunTriggerLiteral: t.TypeAlias = t.Literal["manual", "schedule", "retest", "api"]
"""The values of :class:`RedTeamRunTrigger`, which arguments take as plain strings too."""
