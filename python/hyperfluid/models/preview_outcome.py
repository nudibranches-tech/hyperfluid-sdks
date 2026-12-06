# this file is @generated
import typing as t

from ..serialization import StrEnum


class PreviewOutcome(StrEnum):
    """What creating the request would answer."""

    READY = "ready"
    NOT_ENOUGH_APPROVERS = "not_enough_approvers"
    ALREADY_OPEN = "already_open"
    DIFFERENT_OPEN = "different_open"
    TOO_MANY_OPEN = "too_many_open"
    RATE_LIMITED = "rate_limited"
    REFUSED = "refused"


PreviewOutcomeLiteral: t.TypeAlias = t.Literal[
    "ready",
    "not_enough_approvers",
    "already_open",
    "different_open",
    "too_many_open",
    "rate_limited",
    "refused",
]
"""The values of :class:`PreviewOutcome`, which arguments take as plain strings too."""
