# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .branding_spec import BrandingSpec, BrandingSpecParam
    from .mfa_spec import MfaSpec, MfaSpecParam
    from .organizations_spec import OrganizationsSpec, OrganizationsSpecParam
    from .password_policy_spec import PasswordPolicySpec, PasswordPolicySpecParam
    from .pool_connection_spec import PoolConnectionSpec, PoolConnectionSpecParam
    from .sign_up_spec import SignUpSpec, SignUpSpecParam
    from .token_lifetimes_spec import TokenLifetimesSpec, TokenLifetimesSpecParam


@dataclasses.dataclass(kw_only=True)
class UserPoolSpec(BaseModel):
    """The `UserPoolSpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "custom_domain": "customDomain",
        "display_name": "displayName",
        "password_policy": "passwordPolicy",
        "sign_up": "signUp",
        "token_lifetimes": "tokenLifetimes",
    }

    display_name: str
    """Name shown on the sign-in pages and in emails."""

    branding: BrandingSpec | None = None

    connections: list[PoolConnectionSpec] | None = None
    """Pool-wide sign-in methods besides email and password."""

    custom_domain: str | None = None
    """A domain the organization proved with a `DomainVerification`, serving
    the pool instead of an allocated platform host. Absent = platform host."""

    mfa: MfaSpec | None = None

    organizations: OrganizationsSpec | None = None

    passkeys: bool | None = None
    """Passkey sign-in. Absent = platform default."""

    password_policy: PasswordPolicySpec | None = None

    sign_up: SignUpSpec | None = None

    token_lifetimes: TokenLifetimesSpec | None = None


class _UserPoolSpecParamRequired(t.TypedDict):
    displayName: str
    """Name shown on the sign-in pages and in emails."""


class UserPoolSpecParam(_UserPoolSpecParamRequired, total=False):
    """The JSON of :class:`UserPoolSpec` as a dict, keyed by its JSON names: methods take either."""

    branding: BrandingSpec | BrandingSpecParam | None

    connections: t.Sequence[PoolConnectionSpec | PoolConnectionSpecParam]
    """Pool-wide sign-in methods besides email and password."""

    customDomain: str | None
    """A domain the organization proved with a `DomainVerification`, serving
    the pool instead of an allocated platform host. Absent = platform host."""

    mfa: MfaSpec | MfaSpecParam | None

    organizations: OrganizationsSpec | OrganizationsSpecParam | None

    passkeys: bool | None
    """Passkey sign-in. Absent = platform default."""

    passwordPolicy: PasswordPolicySpec | PasswordPolicySpecParam | None

    signUp: SignUpSpec | SignUpSpecParam | None

    tokenLifetimes: TokenLifetimesSpec | TokenLifetimesSpecParam | None
