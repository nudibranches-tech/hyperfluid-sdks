# this file is @generated
import typing as t

from ..serialization import StrEnum


class KafkaSchemaCompatibilityLevel(StrEnum):
    """The values of `KafkaSchemaCompatibilityLevel`; others are kept as received."""

    BACKWARD = "BACKWARD"
    BACKWARD_TRANSITIVE = "BACKWARD_TRANSITIVE"
    FORWARD = "FORWARD"
    FORWARD_TRANSITIVE = "FORWARD_TRANSITIVE"
    FULL = "FULL"
    FULL_TRANSITIVE = "FULL_TRANSITIVE"
    NONE = "NONE"


KafkaSchemaCompatibilityLevelLiteral: t.TypeAlias = t.Literal[
    "BACKWARD",
    "BACKWARD_TRANSITIVE",
    "FORWARD",
    "FORWARD_TRANSITIVE",
    "FULL",
    "FULL_TRANSITIVE",
    "NONE",
]
"""The values of :class:`KafkaSchemaCompatibilityLevel`, which arguments take as plain strings too."""
