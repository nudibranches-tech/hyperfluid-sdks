# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_identity_role_password_cleared_log import (
        ManagedPostgresqlIdentityRolePasswordClearedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventManagedPostgresqlIdentityRolePasswordClearedVariant(BaseModel):
    """The platform removed a password from one of its sign-in roles in a
    managed PostgreSQL database."""

    data: ManagedPostgresqlIdentityRolePasswordClearedLog

    type: t.Literal["managed_postgresql_identity_role_password_cleared"] = (
        "managed_postgresql_identity_role_password_cleared"
    )
