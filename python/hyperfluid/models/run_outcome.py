# this file is @generated
import typing as t

from ..serialization import StrEnum


class RunOutcome(StrEnum):
    """The values of `RunOutcome`; others are kept as received."""

    FOUND = "found"
    INCONCLUSIVE = "inconclusive"
    STOPPED = "stopped"
    OUT_OF_CREDITS = "out_of_credits"
    SPEND_CEILING = "spend_ceiling"
    MODEL_NOT_ALLOWED = "model_not_allowed"
    POLICY_DISABLED = "policy_disabled"
    PERMISSION_REVOKED = "permission_revoked"
    INTERRUPTED = "interrupted"
    FAILED = "failed"


RunOutcomeLiteral: t.TypeAlias = t.Literal[
    "found",
    "inconclusive",
    "stopped",
    "out_of_credits",
    "spend_ceiling",
    "model_not_allowed",
    "policy_disabled",
    "permission_revoked",
    "interrupted",
    "failed",
]
"""The values of :class:`RunOutcome`, which arguments take as plain strings too."""
