# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_certification_view import McpCertificationView
    from .mcp_credential_mode import McpCredentialMode
    from .mcp_effective_limits import McpEffectiveLimits
    from .mcp_offered_tool import McpOfferedTool


@dataclasses.dataclass(kw_only=True)
class McpOfferedServer(BaseModel):
    """A server the platform offers to the organization."""

    available: bool
    """Whether the platform can serve it now."""

    certifications: list[McpCertificationView]

    credential_mode: McpCredentialMode

    display_name: str

    entry: str
    """Name of the catalog entry."""

    limits: McpEffectiveLimits

    missing_certifications: list[str]
    """Certifications the organization requires and this server does not have."""

    run_by_platform: bool
    """Whether the server runs on this platform rather than at a third party."""

    suggested_name: str
    """A name no server of the organization ever had."""

    suspended_by_platform: bool

    tools: list[McpOfferedTool]
    """The approved tools."""

    description: str | None = None

    origin: str | None = None
    """Public address the organization's credential is sent to. `null` for a
    server run by the platform."""

    publisher: str | None = None

    server: str | None = None
    """Name of the organization's server for this entry, when it has one."""

    target_generation: int | None = None
    """Send it back with the organization's credential."""
