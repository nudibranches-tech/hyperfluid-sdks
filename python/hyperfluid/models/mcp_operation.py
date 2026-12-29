# this file is @generated
import typing as t

from ..serialization import StrEnum


class McpOperation(StrEnum):
    """The MCP operation."""

    MCP_CALL = "mcp.call"
    MCP_LIST = "mcp.list"


McpOperationLiteral: t.TypeAlias = t.Literal["mcp.call", "mcp.list"]
"""The values of :class:`McpOperation`, which arguments take as plain strings too."""
