# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceAccountCrdConfig(BaseModel):
    """Keycloak-client settings read back from the `ServiceAccount` CRD, for the
    console's configuration screen. These live only on the CRD — the console
    database row carries identity and credentials, not client settings."""

    client_id: str

    direct_access_grants_enabled: bool

    enabled: bool

    public_client: bool
    """`true` means a browser-flow (public) client that authenticates without a
    secret. Such an account has no downloadable credentials."""

    ready: bool
    """`true` once the operator has reconciled the spec into Keycloak."""

    redirect_uris: list[str]

    secret_rotation_pending: bool
    """Set while a requested secret rotation has not been applied yet."""

    service_accounts_enabled: bool

    web_origins: list[str]

    description: str | None = None
