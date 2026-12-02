# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdUnresolvedReason(StrEnum):
    """The values of `ArgocdUnresolvedReason`; others are kept as received."""

    NOT_CONNECTED = "not_connected"
    NOT_FOUND = "not_found"
    OUTSIDE_ENVIRONMENT = "outside_environment"
    UNREACHABLE = "unreachable"
    TOKEN_REJECTED = "token_rejected"
    BUSY = "busy"
    TIMEOUT = "timeout"


ArgocdUnresolvedReasonLiteral: t.TypeAlias = t.Literal[
    "not_connected",
    "not_found",
    "outside_environment",
    "unreachable",
    "token_rejected",
    "busy",
    "timeout",
]
"""The values of :class:`ArgocdUnresolvedReason`, which arguments take as plain strings too."""
