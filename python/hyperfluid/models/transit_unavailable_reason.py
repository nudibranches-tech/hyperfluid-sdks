# this file is @generated
import typing as t

from ..serialization import StrEnum


class TransitUnavailableReason(StrEnum):
    """Why an environment has no usable transit bucket."""

    NOT_PROVISIONED = "not_provisioned"
    NOT_READY = "not_ready"
    OTHER_ZONE = "other_zone"
    DISABLED = "disabled"


TransitUnavailableReasonLiteral: t.TypeAlias = t.Literal[
    "not_provisioned", "not_ready", "other_zone", "disabled"
]
"""The values of :class:`TransitUnavailableReason`, which arguments take as plain strings too."""
