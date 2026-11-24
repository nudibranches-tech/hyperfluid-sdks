# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .s3_versioned_key import S3VersionedKey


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

    denied_versions: list[S3VersionedKey] | None = None
    """The subset of `versions` a multi-delete's policy refused."""

    object: str | None = None

    prefix: str | None = None

    requested_retention: dict[str, t.Any] | None = None
    """The Object Lock state the request asked for (`mode`, `retain_until`,
    `retain_days`, `legal_hold`), as s0 put it in the input: present on a
    retention or legal-hold request and on a write carrying the inline
    lock headers, so the record names the hold or the period."""

    span_id: str | None = None

    trace_id: str | None = None

    versions: list[S3VersionedKey] | None = None
    """The (key, version) pairs a versioned delete named."""
