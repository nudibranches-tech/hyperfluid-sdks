# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpUsageFreshness(StrEnum):
    """The values of `McpUsageFreshness`; others are kept as received."""

    CURRENT = "current"
    LATE = "late"


McpUsageFreshnessLiteral: t.TypeAlias = t.Literal["current", "late"]
"""The values of :class:`McpUsageFreshness`, which arguments take as plain strings too."""
