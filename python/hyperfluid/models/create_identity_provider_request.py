# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .identity_provider_kind import IdentityProviderKind


@dataclasses.dataclass(kw_only=True)
class CreateIdentityProviderRequest(BaseModel):
    """The `CreateIdentityProviderRequest` object."""

    alias: str

    client_id: str

    client_secret: str
    """Required on create; pushed to Keycloak and never stored console-side."""

    display_name: str

    kind: IdentityProviderKind

    enabled: bool | None = None

    oidc_base_url: str | None | Unset = UNSET
    """Required when `kind` is `oidc`."""
