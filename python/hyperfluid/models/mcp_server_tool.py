# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_tool_effect import McpToolEffect


@dataclasses.dataclass(kw_only=True)
class McpServerTool(BaseModel):
    """The `McpServerTool` object."""

    approved: bool

    blocked_by_write_rule: bool
    """Enabled, and refused because the organization's `mcp_gateway_write_tools`
    rule is off."""

    enabled: bool

    name: str

    description: str | None = None

    effect: McpToolEffect | None = None

    title: str | None = None
