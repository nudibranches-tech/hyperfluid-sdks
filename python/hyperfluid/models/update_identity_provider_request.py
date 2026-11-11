# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .saml_settings import SamlSettings, SamlSettingsParam


@dataclasses.dataclass(kw_only=True)
class UpdateIdentityProviderRequest(BaseModel):
    """The `UpdateIdentityProviderRequest` object."""

    display_name: str

    client_id: str | None | Unset = UNSET
    """Required for `github`, `google` and `oidc`; must be absent for `saml`."""

    client_secret: str | None | Unset = UNSET
    """Optional on update — when omitted or empty, the secret already stored in
    Keycloak is left untouched."""

    enabled: bool | None = None

    oidc_base_url: str | None | Unset = UNSET

    saml: SamlSettings | SamlSettingsParam | None | Unset = UNSET


class _UpdateIdentityProviderRequestParamRequired(t.TypedDict):
    display_name: str


class UpdateIdentityProviderRequestParam(
    _UpdateIdentityProviderRequestParamRequired, total=False
):
    """The JSON of :class:`UpdateIdentityProviderRequest` as a dict, keyed by its JSON names: methods take either."""

    client_id: str | None
    """Required for `github`, `google` and `oidc`; must be absent for `saml`."""

    client_secret: str | None
    """Optional on update — when omitted or empty, the secret already stored in
    Keycloak is left untouched."""

    enabled: bool

    oidc_base_url: str | None

    saml: SamlSettings | SamlSettingsParam | None
