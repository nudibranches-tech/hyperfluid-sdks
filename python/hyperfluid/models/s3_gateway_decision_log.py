# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3GatewayDecisionLog(BaseModel):
    """The `S3GatewayDecisionLog` object."""

    action: str

    allow: bool

    backend_id: str

    backend_kind: str

    bucket: str

    decision_id: str

    denied_keys: list[str]

    obligations: dict[str, t.Any]

    organization_id: UUID

    outcome: str

    reason: str

    subject: str

    tenant: str

    backend_status: int | None = None

    copy_source: dict[str, t.Any] | None = None

    delete_keys: list[str] | None = None

    object: str | None = None

    prefix: str | None = None

    span_id: str | None = None

    trace_id: str | None = None
