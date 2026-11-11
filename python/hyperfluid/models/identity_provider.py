# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .identity_provider_kind import IdentityProviderKind
    from .saml_settings import SamlSettings


@dataclasses.dataclass(kw_only=True)
class IdentityProvider(BaseModel):
    """A brokered identity provider as returned to API callers. The client secret
    is deliberately absent — it is write-only and lives only in Keycloak."""

    alias: str
    """Stable identifier and Keycloak alias (e.g. `github`)."""

    display_name: str

    enabled: bool

    kind: IdentityProviderKind

    managed_by_platform: bool
    """Pushed into the organization by the platform administrator: shown, but
    it cannot be edited or deleted here."""

    suspended_by_platform: bool
    """Disabled by the platform while one of its providers owns this
    organization's sign-in; re-enabled by the platform when it lets go."""

    client_id: str | None = None
    """OAuth client ID; absent for a SAML provider."""

    oidc_base_url: str | None = None
    """Issuer/base URL, present only for a custom OIDC provider."""

    saml: SamlSettings | None = None
