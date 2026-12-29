# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_identity_login_log import ManagedPostgresqlIdentityLoginLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventManagedPostgresqlIdentityLoginEnrolledVariant(BaseModel):
    """A member asked for a role in a managed PostgreSQL database, to sign in
    to it with the organization account."""

    data: ManagedPostgresqlIdentityLoginLog

    type: t.Literal["managed_postgresql_identity_login_enrolled"] = (
        "managed_postgresql_identity_login_enrolled"
    )
