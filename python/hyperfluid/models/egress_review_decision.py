# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressReviewDecision(StrEnum):
    """What a reviewer decided on a proposed item: the organization's reviewers
    accept, refuse or escalate; the cockpit accepts or refuses an escalated one."""

    ACCEPTED = "accepted"
    REFUSED = "refused"
    ESCALATED = "escalated"
    COCKPIT_ACCEPTED = "cockpit_accepted"
    COCKPIT_REFUSED = "cockpit_refused"


EgressReviewDecisionLiteral: t.TypeAlias = t.Literal[
    "accepted", "refused", "escalated", "cockpit_accepted", "cockpit_refused"
]
"""The values of :class:`EgressReviewDecision`, which arguments take as plain strings too."""
