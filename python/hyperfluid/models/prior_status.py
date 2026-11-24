# this file is @generated
import typing as t

from ..serialization import StrEnum


class PriorStatus(StrEnum):
    """The values of `PriorStatus`; others are kept as received."""

    NEW = "new"
    PRIOR_CONFIRMED_SAME_SOURCE = "prior_confirmed_same_source"
    PRIOR_CONFIRMED_CHANGED_SOURCE = "prior_confirmed_changed_source"
    PRIOR_NEEDS_VALIDATION = "prior_needs_validation"
    PRIOR_DEFERRED = "prior_deferred"
    PRIOR_BLOCKED = "prior_blocked"
    PRIOR_OUT_OF_SCOPE = "prior_out_of_scope"
    PRIOR_COVERED_SAME_SOURCE = "prior_covered_same_source"
    PRIOR_COVERED_CHANGED_SOURCE = "prior_covered_changed_source"
    PRIOR_REJECTED_CLAIM_CHANGED = "prior_rejected_claim_changed"
    NONE = "none"


PriorStatusLiteral: t.TypeAlias = t.Literal[
    "new",
    "prior_confirmed_same_source",
    "prior_confirmed_changed_source",
    "prior_needs_validation",
    "prior_deferred",
    "prior_blocked",
    "prior_out_of_scope",
    "prior_covered_same_source",
    "prior_covered_changed_source",
    "prior_rejected_claim_changed",
    "none",
]
"""The values of :class:`PriorStatus`, which arguments take as plain strings too."""
