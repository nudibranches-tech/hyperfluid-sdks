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


@dataclasses.dataclass(kw_only=True)
class CreateIdentityProviderRequest(BaseModel):
    """The `CreateIdentityProviderRequest` object."""

    alias: str

    client_id: str

    client_secret: str
    """Required on create; pushed to Keycloak and never stored console-side."""

    display_name: str

    kind: IdentityProviderKind | IdentityProviderKindLiteral

    enabled: bool | None = None

    oidc_base_url: str | None | Unset = UNSET
    """Required when `kind` is `oidc`."""


class _CreateIdentityProviderRequestParamRequired(t.TypedDict):
    alias: str

    client_id: str

    client_secret: str
    """Required on create; pushed to Keycloak and never stored console-side."""

    display_name: str

    kind: IdentityProviderKind | IdentityProviderKindLiteral


class CreateIdentityProviderRequestParam(
    _CreateIdentityProviderRequestParamRequired, total=False
):
    """The JSON of :class:`CreateIdentityProviderRequest` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool

    oidc_base_url: str | None
    """Required when `kind` is `oidc`."""
