# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .identity_provider_kind import IdentityProviderKind


@dataclasses.dataclass(kw_only=True)
class IdentityProvider(BaseModel):
    """A brokered identity provider as returned to API callers. The client secret
    is deliberately absent — it is write-only and lives only in Keycloak."""

    alias: str
    """Stable identifier and Keycloak alias (e.g. `github`)."""

    client_id: str

    display_name: str

    enabled: bool

    kind: IdentityProviderKind

    oidc_base_url: str | None = None
    """Issuer/base URL, present only for a custom OIDC provider."""
