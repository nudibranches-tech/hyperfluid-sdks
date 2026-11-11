# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .identity_provider_kind import (
        IdentityProviderKind,
        IdentityProviderKindLiteral,
    )
    from .saml_settings import SamlSettings, SamlSettingsParam


@dataclasses.dataclass(kw_only=True)
class CreateIdentityProviderRequest(BaseModel):
    """The `CreateIdentityProviderRequest` object."""

    alias: str

    display_name: str

    kind: IdentityProviderKind | IdentityProviderKindLiteral

    client_id: str | None | Unset = UNSET
    """Required for `github`, `google` and `oidc`; must be absent for `saml`."""

    client_secret: str | None | Unset = UNSET
    """Required for `github`, `google` and `oidc`; pushed to Keycloak and never
    stored console-side. Must be absent for `saml`."""

    enabled: bool | None = None

    oidc_base_url: str | None | Unset = UNSET
    """Required when `kind` is `oidc`."""

    saml: SamlSettings | SamlSettingsParam | None | Unset = UNSET


class _CreateIdentityProviderRequestParamRequired(t.TypedDict):
    alias: str

    display_name: str

    kind: IdentityProviderKind | IdentityProviderKindLiteral


class CreateIdentityProviderRequestParam(
    _CreateIdentityProviderRequestParamRequired, total=False
):
    """The JSON of :class:`CreateIdentityProviderRequest` as a dict, keyed by its JSON names: methods take either."""

    client_id: str | None
    """Required for `github`, `google` and `oidc`; must be absent for `saml`."""

    client_secret: str | None
    """Required for `github`, `google` and `oidc`; pushed to Keycloak and never
    stored console-side. Must be absent for `saml`."""

    enabled: bool

    oidc_base_url: str | None
    """Required when `kind` is `oidc`."""

    saml: SamlSettings | SamlSettingsParam | None
