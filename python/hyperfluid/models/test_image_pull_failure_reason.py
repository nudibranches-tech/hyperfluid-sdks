# this file is @generated
import typing as t

from ..serialization import StrEnum


class TestImagePullFailureReason(StrEnum):
    """The values of `TestImagePullFailureReason`; others are kept as received."""

    AUTH = "AUTH"
    NOT_FOUND = "NOT_FOUND"
    TAG_NOT_FOUND = "TAG_NOT_FOUND"
    NETWORK = "NETWORK"
    PROTOCOL = "PROTOCOL"


TestImagePullFailureReasonLiteral: t.TypeAlias = t.Literal[
    "AUTH", "NOT_FOUND", "TAG_NOT_FOUND", "NETWORK", "PROTOCOL"
]
"""The values of :class:`TestImagePullFailureReason`, which arguments take as plain strings too."""
