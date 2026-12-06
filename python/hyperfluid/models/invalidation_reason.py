# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvalidationReason(StrEnum):
    """Why an approval stopped counting. The approval moves to the record of
    invalidated approvals; it is never deleted."""

    ELIGIBILITY_LOST = "eligibility_lost"
    NARROWED = "narrowed"
    MEMBER_LEFT = "member_left"


InvalidationReasonLiteral: t.TypeAlias = t.Literal[
    "eligibility_lost", "narrowed", "member_left"
]
"""The values of :class:`InvalidationReason`, which arguments take as plain strings too."""
