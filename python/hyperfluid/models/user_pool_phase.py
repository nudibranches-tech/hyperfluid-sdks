# this file is @generated
import typing as t

from ..serialization import StrEnum


class UserPoolPhase(StrEnum):
    """The values of `UserPoolPhase`; others are kept as received."""

    PROVISIONING = "Provisioning"
    READY = "Ready"
    POLICY_DENIED = "PolicyDenied"
    ERROR = "Error"


UserPoolPhaseLiteral: t.TypeAlias = t.Literal[
    "Provisioning", "Ready", "PolicyDenied", "Error"
]
"""The values of :class:`UserPoolPhase`, which arguments take as plain strings too."""
