# this file is @generated
import typing as t

from ..serialization import StrEnum


class NetworkVerdict(StrEnum):
    """The values of `NetworkVerdict`; others are kept as received."""

    FORWARDED = "forwarded"
    DROPPED = "dropped"


NetworkVerdictLiteral: t.TypeAlias = t.Literal["forwarded", "dropped"]
"""The values of :class:`NetworkVerdict`, which arguments take as plain strings too."""
