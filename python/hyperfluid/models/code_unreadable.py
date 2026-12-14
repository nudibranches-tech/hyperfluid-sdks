# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeUnreadable(StrEnum):
    """Why a file's text is not shown."""

    BINARY = "binary"
    TOO_LARGE = "too_large"


CodeUnreadableLiteral: t.TypeAlias = t.Literal["binary", "too_large"]
"""The values of :class:`CodeUnreadable`, which arguments take as plain strings too."""
