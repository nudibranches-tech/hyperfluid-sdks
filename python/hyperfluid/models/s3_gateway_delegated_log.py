# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3GatewayDelegatedLog(BaseModel):
    """A request the S3 gateway delegated to the platform's control backend (bucket creation and
    configuration) instead of evaluating policy and proxying it. The platform's control backend, not
    the gateway's policy, decides it, so there is no policy input; this records what was asked and what the control backend
    answered. `decision_id` is the gateway's request id, the `x-s0-request-id` the control
    backend logs."""

    allow: bool
    """The control backend's authorisation answer. False for `denied`, for a request it never
    answered and for an unreadable record."""

    backend_id: str

    backend_kind: str

    bucket: str

    decision_id: str

    operation: str
    """The s3s operation, e.g. `PutBucketCors`."""

    organization_id: UUID

    outcome: str
    """`allowed` | `error` | `denied`, the gateway's own classification of the request."""

    reason: str

    subject: str
    """The caller as the gateway authenticated it, e.g. `sa:alice`."""

    tenant: str

    control_error: str | None = None
    """The S3 error code the control backend answered, when it was an error."""

    control_status: int | None = None
    """The HTTP status the control backend answered; absent when it never did."""

    placement_wait: str | None = None
    """The gateway's note on whether it waited for a new bucket to appear in its bundle
    (CreateBucket) or to leave it (DeleteBucket), present on those two."""

    span_id: str | None = None

    trace_id: str | None = None
