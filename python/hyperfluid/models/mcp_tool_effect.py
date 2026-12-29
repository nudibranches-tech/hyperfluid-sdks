# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpToolEffect(StrEnum):
    """What an admin says a tool does."""

    READ = "read"
    WRITE = "write"


McpToolEffectLiteral: t.TypeAlias = t.Literal["read", "write"]
"""The values of :class:`McpToolEffect`, which arguments take as plain strings too."""
