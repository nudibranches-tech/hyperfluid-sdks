# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiUsageModelKind(StrEnum):
    """Which catalog a model name belongs to."""

    SHARED = "shared"
    ORGANIZATION = "organization"
    EXTERNAL = "external"
    UNKNOWN = "unknown"


AiUsageModelKindLiteral: t.TypeAlias = t.Literal[
    "shared", "organization", "external", "unknown"
]
"""The values of :class:`AiUsageModelKind`, which arguments take as plain strings too."""
