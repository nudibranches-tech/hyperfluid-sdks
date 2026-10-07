# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressVerdictDto(StrEnum):
    """The values of `EgressVerdictDto`; others are kept as received."""

    FORWARDED = "forwarded"
    DROPPED = "dropped"


EgressVerdictDtoLiteral: t.TypeAlias = t.Literal["forwarded", "dropped"]
"""The values of :class:`EgressVerdictDto`, which arguments take as plain strings too."""
