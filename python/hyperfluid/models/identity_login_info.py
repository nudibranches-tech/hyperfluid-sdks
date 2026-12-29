# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .identity_login_endpoint import IdentityLoginEndpoint
    from .identity_login_level import IdentityLoginLevel
    from .identity_login_unavailable_reason import IdentityLoginUnavailableReason
    from .identity_role_state import IdentityRoleState
    from .temporary_password_info import TemporaryPasswordInfo


@dataclasses.dataclass(kw_only=True)
class IdentityLoginInfo(BaseModel):
    """Signing in to one database with the organization account, for the caller."""

    allowed_by_rule: bool
    """The organization's `managed_postgresql_identity_login` security rule."""

    available: bool
    """Whether the database can offer it: `false` comes with a reason."""

    database: str

    enabled: bool
    """Whether the database asks for it (`identity_login` on the database)."""

    endpoints: list[IdentityLoginEndpoint]

    oauth_client_id: str

    oauth_issuer: str

    oauth_scope: str

    preparing: bool
    """The servers do not take the sign-in yet: the platform checks its
    validator, or they restart with it."""

    revocation_stale: bool
    """The database was not brought in line for some minutes: an access taken
    away meanwhile may still be open in connections already made."""

    role_state: IdentityRoleState

    temporary_password: TemporaryPasswordInfo

    ca_pem: str | None = None
    """The certificate authority of the server, to verify it with."""

    conninfo: str | None = None
    """A libpq connection string for the caller, once the role is ready. It
    holds no secret, and expects `ca_pem` in the file `sslrootcert` names.
    Absent while a temporary password is in force."""

    level: IdentityLoginLevel | None = None

    role_name: str | None = None
    """The caller's database role, once enrolled."""

    unavailable_reason: IdentityLoginUnavailableReason | None = None
