# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3GatewaySessionIssuedLog(BaseModel):
    """S3 session credentials were issued. The secret and the session token are never recorded."""

    access_key_id: str

    endpoint: str

    principal_type: str
    """`user` or `service_account`, spelled exactly as the gateway spells them."""

    resource_id: str
    """The harbor slug, named `resource_id` so the audit-log API's existing `resource_id`
    filter (`event->'data'->>'resource_id'`) reaches this event."""

    subject_key: str
    """The subject the session was issued to: `user:<oidc sub>` or `sa:<client id>`."""

    tenant: str

    expires_at: str | None = None
    """RFC 3339 UTC, as reported by the gateway."""
