# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecurityDecisionLogResponse(BaseModel):
    """The `SecurityDecisionLogResponse` object."""

    decision: str

    evaluated_switches: t.Any

    operation: str

    resource_path: str

    resource_type: str

    user_context: t.Any

    user_id: str

    client_ip: str | None = None

    data_dock_id: UUID | None = None

    decision_reason: str | None = None

    evaluated_restrictions: t.Any = None

    query_hash: str | None = None

    request_id: UUID | None = None

    user_agent: str | None = None
