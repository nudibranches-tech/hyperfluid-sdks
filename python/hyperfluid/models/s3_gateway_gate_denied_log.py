# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3GatewayGateDeniedLog(BaseModel):
    """A request the S3 gateway refused at its pre-policy gate. There is no
    principal to attribute it to (an unsigned request, a forged or expired
    credential); the org is the gateway's own, stamped by the operator, so the
    event reads as "an access attempt against this org's gateway"."""

    decision_id: str

    operation: str
    """The s3s operation the request resolved to, e.g. `ListObjectsV2`."""

    organization_id: UUID

    reason: str

    stage: str
    """`anonymous` | `operation_not_enforced` | `identity_rejected` | `tenant_not_routable`."""

    suppressed_since_last: int
    """Gate denials the gateway rate-limited away since the last one it
    recorded; non-zero means the stream is sampled."""

    access_key_id: str | None = None
    """The access-key id presented, when one was (never the secret)."""

    span_id: str | None = None

    tenant: str | None = None

    trace_id: str | None = None
