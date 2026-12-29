# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccountIdentityProvider(BaseModel):
    """The `AccountIdentityProvider` object."""

    alias: str
    """Alias of the provider in the organization's realm, the argument of the `idp_link` account
    action."""

    display_name: str

    enforced_by_platform: bool
    """The organization's sign-in is enforced through this provider by the
    platform administrator: the link cannot be removed."""

    linked: bool

    suspended_by_platform: bool
    """Disabled by the platform while another provider owns the organization's
    sign-in: it cannot be linked or used meanwhile."""

    username: str | None = None
    """The account's username at that provider, when linked."""
