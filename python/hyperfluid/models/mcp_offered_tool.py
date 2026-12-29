# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_tool_effect import McpToolEffect


@dataclasses.dataclass(kw_only=True)
class McpOfferedTool(BaseModel):
    """A tool as its approved definition describes it."""

    effect: McpToolEffect

    name: str

    description: str | None = None

    title: str | None = None
