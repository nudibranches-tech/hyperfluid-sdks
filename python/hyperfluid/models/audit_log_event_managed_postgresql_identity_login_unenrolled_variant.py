# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_identity_login_log import ManagedPostgresqlIdentityLoginLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventManagedPostgresqlIdentityLoginUnenrolledVariant(BaseModel):
    """A member gave that role up."""

    data: ManagedPostgresqlIdentityLoginLog

    type: t.Literal["managed_postgresql_identity_login_unenrolled"] = (
        "managed_postgresql_identity_login_unenrolled"
    )
