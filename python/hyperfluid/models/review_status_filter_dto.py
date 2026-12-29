# this file is @generated
import typing as t

from ..serialization import StrEnum


class ReviewStatusFilterDto(StrEnum):
    """The values of `ReviewStatusFilterDto`; others are kept as received."""

    PROPOSED = "proposed"
    REFUSED = "refused"
    ESCALATED = "escalated"


ReviewStatusFilterDtoLiteral: t.TypeAlias = t.Literal[
    "proposed", "refused", "escalated"
]
"""The values of :class:`ReviewStatusFilterDto`, which arguments take as plain strings too."""
