# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_server_state import McpServerState


@dataclasses.dataclass(kw_only=True)
class McpServerSummary(BaseModel):
    """The `McpServerSummary` object."""

    display_name: str

    entry: str

    missing_certifications: list[str]

    name: str

    reason: str
    """The platform's word for `state`."""

    state: McpServerState

    tools_approved: int

    tools_enabled: int

    write_tools_enabled: int

    publisher: str | None = None
