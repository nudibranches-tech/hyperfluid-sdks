# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_call_reason import McpCallReason
    from .mcp_call_state import McpCallState
    from .mcp_caller import McpCaller


@dataclasses.dataclass(kw_only=True)
class McpServerCall(BaseModel):
    """The `McpServerCall` object."""

    at: datetime

    call_id: UUID

    caller: McpCaller

    repeated: int
    """Identical refusals this line stands for; 1 otherwise."""

    state: McpCallState

    duration_ms: int | None = None

    reason: McpCallReason | None = None

    tool: str | None = None
    """As the caller wrote it: on a refused call it may name no tool that exists."""

    upstream_status: int | None = None
    """HTTP status of the server's answer."""
