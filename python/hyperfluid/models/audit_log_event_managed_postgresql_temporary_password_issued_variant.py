# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_temporary_password_log import (
        ManagedPostgresqlTemporaryPasswordLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventManagedPostgresqlTemporaryPasswordIssuedVariant(BaseModel):
    """A member asked for a temporary password for a managed PostgreSQL
    database."""

    data: ManagedPostgresqlTemporaryPasswordLog

    type: t.Literal["managed_postgresql_temporary_password_issued"] = (
        "managed_postgresql_temporary_password_issued"
    )
