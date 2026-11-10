# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateIdentityProviderRequest(BaseModel):
    """The `UpdateIdentityProviderRequest` object."""

    client_id: str

    display_name: str

    client_secret: str | None | Unset = UNSET
    """Optional on update — when omitted or empty, the secret already stored in
    Keycloak is left untouched."""

    enabled: bool | None = None

    oidc_base_url: str | None | Unset = UNSET


class _UpdateIdentityProviderRequestParamRequired(t.TypedDict):
    client_id: str

    display_name: str


class UpdateIdentityProviderRequestParam(
    _UpdateIdentityProviderRequestParamRequired, total=False
):
    """The JSON of :class:`UpdateIdentityProviderRequest` as a dict, keyed by its JSON names: methods take either."""

    client_secret: str | None
    """Optional on update — when omitted or empty, the secret already stored in
    Keycloak is left untouched."""

    enabled: bool

    oidc_base_url: str | None
