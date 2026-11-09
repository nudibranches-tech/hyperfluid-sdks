# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .account_credential import AccountCredential
    from .account_identity_provider import AccountIdentityProvider
    from .account_password import AccountPassword


@dataclasses.dataclass(kw_only=True)
class AccountOverview(BaseModel):
    """The caller's own account in the organization's identity realm."""

    identity_providers: list[AccountIdentityProvider]
    """The organization's enabled identity providers, plus any other the account is linked to."""

    mfa_required: bool
    """The organization requires every member to use an authenticator app."""

    otp_authenticators: list[AccountCredential]
    """Registered authenticator apps (TOTP)."""

    username: str

    created_at: datetime | None = None

    email: str | None = None

    first_name: str | None = None

    last_name: str | None = None

    password: AccountPassword | None = None
