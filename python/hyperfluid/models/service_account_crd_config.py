# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceAccountCrdConfig(BaseModel):
    """Client settings of a service account."""

    client_id: str

    direct_access_grants_enabled: bool

    enabled: bool

    public_client: bool
    """`true` means a browser-flow (public) client that authenticates without a
    secret. Such an account has no downloadable credentials."""

    ready: bool
    """`true` once the platform has applied the settings."""

    redirect_uris: list[str]

    secret_rotation_pending: bool
    """Set while a requested secret rotation has not been applied yet."""

    service_accounts_enabled: bool

    web_origins: list[str]

    description: str | None = None
