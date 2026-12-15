# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSessionPurposeDto(StrEnum):
    """The values of `CodeSessionPurposeDto`; others are kept as received."""

    GENERAL = "general"
    SECURITY_REVIEW = "security_review"
    AUTOMATED = "automated"


CodeSessionPurposeDtoLiteral: t.TypeAlias = t.Literal[
    "general", "security_review", "automated"
]
"""The values of :class:`CodeSessionPurposeDto`, which arguments take as plain strings too."""
