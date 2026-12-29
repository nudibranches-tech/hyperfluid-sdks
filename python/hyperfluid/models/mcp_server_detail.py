# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_certification_view import McpCertificationView
    from .mcp_effective_limits import McpEffectiveLimits
    from .mcp_limits import McpLimits
    from .mcp_server_credential_view import McpServerCredentialView
    from .mcp_server_summary import McpServerSummary
    from .mcp_server_tool import McpServerTool


@dataclasses.dataclass(kw_only=True)
class McpServerDetail(BaseModel):
    """The `McpServerDetail` object."""

    all_approved_tools: bool

    certifications: list[McpCertificationView]

    credential: McpServerCredentialView

    effective_limits: McpEffectiveLimits

    generation: int
    """Send it back with an update."""

    platform_limits: McpEffectiveLimits

    summary: McpServerSummary

    tools: list[McpServerTool]
    """Every approved tool, and the enabled ones that are not any more."""

    write_tools_allowed: bool

    connection_url: str | None = None
    """Address for an agent, `null` when the installation publishes no gateway."""

    limits: McpLimits | None = None

    target_generation: int | None = None
    """Send it back with a credential."""
