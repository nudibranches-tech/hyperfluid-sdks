# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSandboxSizeDto(StrEnum):
    """The values of `CodeSandboxSizeDto`; others are kept as received."""

    SMALL = "small"
    MEDIUM = "medium"
    LARGE = "large"


CodeSandboxSizeDtoLiteral: t.TypeAlias = t.Literal["small", "medium", "large"]
"""The values of :class:`CodeSandboxSizeDto`, which arguments take as plain strings too."""
