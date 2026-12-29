# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_credential_mode import McpCredentialMode
    from .mcp_credential_state import McpCredentialState


@dataclasses.dataclass(kw_only=True)
class McpServerCredentialView(BaseModel):
    """The `McpServerCredentialView` object."""

    mode: McpCredentialMode

    state: McpCredentialState

    entered_for: str | None = None
    """Address the stored credential is sent to, for a public server."""

    origin: str | None = None
    """Address one entered now would be sent to."""
