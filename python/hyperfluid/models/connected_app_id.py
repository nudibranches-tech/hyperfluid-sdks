# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConnectedAppId(StrEnum):
    """An app users sign in to from their own tools, named by its client id."""

    HFCTL = "hfctl"
    HF_MCP = "hf-mcp"
    HF_MCP_HOSTED = "hf-mcp-hosted"


ConnectedAppIdLiteral: t.TypeAlias = t.Literal["hfctl", "hf-mcp", "hf-mcp-hosted"]
"""The values of :class:`ConnectedAppId`, which arguments take as plain strings too."""
