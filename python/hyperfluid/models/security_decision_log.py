# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .restriction_evaluation_result import RestrictionEvaluationResult
    from .security_decision import SecurityDecision
    from .security_resource_type import SecurityResourceType


@dataclasses.dataclass(kw_only=True)
class SecurityDecisionLog(BaseModel):
    """A security decision log entry for the audit log system.

    This is the data payload stored in the `event` JSONB column of the `audit_logs` table."""

    decision: SecurityDecision

    evaluated_switches: dict[str, t.Any]
    """Security switches state at decision time."""

    operation: str
    """Operation being performed (e.g., "SelectFromColumns", "InsertIntoTable")."""

    resource_path: str
    """Full path to the resource (e.g., "catalog.schema.table.column")."""

    resource_type: SecurityResourceType

    user_context: dict[str, t.Any]
    """Snapshot of user context at decision time (attributes, clearance, etc.)."""

    user_id: str
    """User identifier (email or OAuth ID)."""

    client_ip: str | None = None
    """Client IP address."""

    data_dock_id: UUID | None = None
    """Data dock being accessed."""

    decision_reason: str | None = None
    """Human-readable reason for the decision (especially for denials)."""

    evaluated_restrictions: list[RestrictionEvaluationResult] | None = None
    """Contextual restrictions that were evaluated."""

    query_hash: str | None = None
    """SHA256 hash of the query for grouping similar queries."""

    request_id: UUID | None = None
    """Correlation ID for distributed tracing."""

    user_agent: str | None = None
    """User agent string."""
