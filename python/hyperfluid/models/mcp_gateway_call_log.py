# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audit_credential import AuditCredential
    from .audit_phase import AuditPhase
    from .call_outcome import CallOutcome
    from .mcp_operation import McpOperation


@dataclasses.dataclass(kw_only=True)
class McpGatewayCallLog(BaseModel):
    """One record of an MCP gateway call."""

    bytes_in: int

    bytes_out: int

    call_id: UUID

    credential: AuditCredential

    data_tags: list[str]

    operation: McpOperation

    organization_id: UUID

    phase: AuditPhase

    record_id: UUID
    """Derived from the organization, the call and the phase: writing the same
    moment of the same call twice leaves one record."""

    repeated: int
    """How many identical refusals the record stands for; 1 otherwise."""

    required_certifications: list[str]

    resource_id: str
    """`<server>`, or `<server>/<tool>`."""

    server: str

    acts_for_user_id: UUID | None = None
    """The user a personal key acts for (`users.id`)."""

    body_hmac: str | None = None
    """HMAC-SHA256 of the forwarded bytes' SHA-256, under the organization's key."""

    definition_hash: str | None = None
    """SHA-256 of the approved tool definition."""

    duration_ms: int | None = None

    entry: str | None = None
    """The catalog entry the server comes from."""

    outcome: CallOutcome | None = None

    protocol_version: str | None = None

    reason: str | None = None
    """A short machine-readable reason when the call did not succeed."""

    tool: str | None = None

    upstream_host: str | None = None

    upstream_status: int | None = None
