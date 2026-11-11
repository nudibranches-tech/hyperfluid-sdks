# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3GatewayAccessSummaryLog(BaseModel):
    """Allowed reads or lists of one platform service account, one session and one
    operation on one bucket, that the S3 gateway folded into one record
    (s0 ADR-011, hyperfluid ADR-0047 D6). It names the volume, not the objects."""

    action: str
    """`read_objects` | `list_objects` | `read`."""

    backend_id: str

    bucket: str

    decision_id: str
    """The first folded request's decision id."""

    first_at: str
    """RFC 3339: the earliest and latest decision times folded in."""

    last_at: str

    method: str

    operation: str
    """The s3s operation, e.g. `GetObject`."""

    organization_id: UUID

    presigned: bool

    requests: int

    subject: str
    """The service account's client id."""

    tenant: str

    access_key_id: str | None = None
    """The access-key id the requests were signed with (never the secret)."""

    object_name: str | None = None
    """The control plane's name for the bucket, when the bundle placed it."""

    span_id: str | None = None

    trace_id: str | None = None
