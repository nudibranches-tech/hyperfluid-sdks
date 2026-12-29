# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpCallState(StrEnum):
    """The values of `McpCallState`; others are kept as received."""

    SUCCEEDED = "succeeded"
    FAILED = "failed"
    REFUSED = "refused"
    UNKNOWN = "unknown"
    PENDING = "pending"


McpCallStateLiteral: t.TypeAlias = t.Literal[
    "succeeded", "failed", "refused", "unknown", "pending"
]
"""The values of :class:`McpCallState`, which arguments take as plain strings too."""
