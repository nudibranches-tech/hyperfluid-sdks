# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_import_created_log import ManagedPostgresqlImportCreatedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventManagedPostgresqlImportCreatedVariant(BaseModel):
    """A principal started loading a staged dump into a managed PostgreSQL
    instance. Recorded because the import replays arbitrary SQL as the
    chosen database role, which is a write no other trail attributes to a
    person."""

    data: ManagedPostgresqlImportCreatedLog

    type: t.Literal["managed_postgresql_import_created"] = (
        "managed_postgresql_import_created"
    )
