# this file is @generated
import typing as t

from ..serialization import StrEnum


class UsageSource(StrEnum):
    """Which store backs a consumption read."""

    REALTIME = "realtime"
    HISTORY = "history"


UsageSourceLiteral: t.TypeAlias = t.Literal["realtime", "history"]
"""The values of :class:`UsageSource`, which arguments take as plain strings too."""
