# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccountIdentityProvider(BaseModel):
    """The `AccountIdentityProvider` object."""

    alias: str
    """Alias in the organization's realm, the argument of Keycloak's `idp_link` action."""

    display_name: str

    linked: bool

    username: str | None = None
    """The account's username at that provider, when linked."""
