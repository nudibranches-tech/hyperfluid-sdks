# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpToolCallOutcome(StrEnum):
    """How an MCP tool call ended."""

    SUCCEEDED = "succeeded"
    FAILED = "failed"
    REFUSED = "refused"


McpToolCallOutcomeLiteral: t.TypeAlias = t.Literal["succeeded", "failed", "refused"]
"""The values of :class:`McpToolCallOutcome`, which arguments take as plain strings too."""
