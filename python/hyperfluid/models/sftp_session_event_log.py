# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_session_event_kind import SftpSessionEventKind


@dataclasses.dataclass(kw_only=True)
class SftpSessionEventLog(BaseModel):
    """A connection-level event of the SFTP front: a login, a failed login, a ban, a
    pre-auth refusal or a disconnect (s0 ADR-014 D13, `path = sftp/session`).

    `organization_id` is the organization whose **endpoint** received the
    connection, read from the gateway-set label, never from `login` or `tenant`
    (both are client claims on a failed login). `suppressed_since_last` is a
    count of budgeted events s0 did not record: it is stored as is, never
    multiplied into events."""

    allow: bool

    client_ip: str

    client_ip_untrusted: bool
    """`true` when the gateway cannot see the partner's address (it is the
    node's or a load balancer's): do not read `client_ip` as the partner's."""

    decision_id: str

    event: SftpSessionEventKind

    organization_id: UUID

    reason: str

    session_id: str

    suppressed_since_last: int
    """Budgeted events the gateway did not record since the last one it did;
    non-zero means the stream is sampled."""

    auth_method: str | None = None
    """`publickey` | `openssh-cert`."""

    bytes_in: int | None = None

    bytes_out: int | None = None

    cert_key_id: str | None = None

    credential_mismatch: bool | None = None
    """`auth_failed` only: the credential did not match (counts toward a ban)."""

    duration_secs: int | None = None
    """`disconnected` only."""

    key_fingerprint: str | None = None

    key_type: str | None = None

    login: str | None = None
    """The login the client claimed; unverified unless the event is
    `auth_succeeded` or `disconnected`."""

    operations: int | None = None

    span_id: str | None = None

    tenant: str | None = None

    trace_id: str | None = None
