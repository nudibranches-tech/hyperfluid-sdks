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

    login: str | None = None
    """`gateway.session.login`: the login of the SFTP session the decision belongs to."""

    object: str | None = None

    prefix: str | None = None

    protocol: str | None = None
    """`input.request.protocol`: `sftp` for a decision of the SFTP front; on an S3
    record `s3`, or absent from a gateway that predates the SFTP front."""

    requested_retention: dict[str, t.Any] | None = None
    """The Object Lock state the request asked for (`mode`, `retain_until`,
    `retain_days`, `legal_hold`), as s0 put it in the input: present on a
    retention or legal-hold request and on a write carrying the inline
    lock headers, so the record names the hold or the period."""

    session_id: str | None = None
    """`gateway.session.session_id`: joins the decision to its [`SftpSessionEventLog`] rows."""

    sftp_op: str | None = None
    """`gateway.session.sftp_op`: the SFTP request (`OPEN`, `RENAME`…)."""

    span_id: str | None = None

    trace_id: str | None = None

    versions: list[S3VersionedKey] | None = None
    """The (key, version) pairs a versioned delete named."""
