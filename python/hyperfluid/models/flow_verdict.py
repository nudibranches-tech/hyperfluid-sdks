# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlowVerdict(StrEnum):
    """The values of `FlowVerdict`; others are kept as received."""

    FORWARDED = "forwarded"
    DROPPED = "dropped"


FlowVerdictLiteral: t.TypeAlias = t.Literal["forwarded", "dropped"]
"""The values of :class:`FlowVerdict`, which arguments take as plain strings too."""
