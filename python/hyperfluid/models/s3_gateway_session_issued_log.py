# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3GatewaySessionIssuedLog(BaseModel):
    """Never add `SecretAccessKey` or `SessionToken` here — the same line
    `outbound::sts_service::redact::SECRET_ELEMENTS` draws."""

    access_key_id: str

    endpoint: str

    principal_type: str
    """`user` or `service_account`, spelled exactly as the gateway spells them."""

    resource_id: str
    """The harbor slug, named `resource_id` so the audit-log API's existing `resource_id`
    filter (`event->'data'->>'resource_id'`) reaches this event."""

    subject_key: str
    """The prefixed bundle subject key (`user:<oidc sub>` / `sa:<keycloak client id>`),
    as the gateway's decision records key it."""

    tenant: str

    expires_at: str | None = None
    """RFC 3339 UTC, as reported by the gateway."""
