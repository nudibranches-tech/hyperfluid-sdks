# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressItemStatusDto(StrEnum):
    """The values of `EgressItemStatusDto`; others are kept as received."""

    ACCEPTED = "accepted"
    PROPOSED = "proposed"
    REFUSED = "refused"
    EXPIRED = "expired"


EgressItemStatusDtoLiteral: t.TypeAlias = t.Literal[
    "accepted", "proposed", "refused", "expired"
]
"""The values of :class:`EgressItemStatusDto`, which arguments take as plain strings too."""
