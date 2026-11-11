# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvitationIdentityProvider(BaseModel):
    """An identity provider offered on the invitation page, so the invitee can
    sign in through it instead of setting a password. Only the fields the public
    invite page needs — never any secret."""

    alias: str

    display_name: str

    enforced: bool
    """The organization signs in only through this provider (a platform
    provider in exclusive mode): the invite page offers no password form."""
