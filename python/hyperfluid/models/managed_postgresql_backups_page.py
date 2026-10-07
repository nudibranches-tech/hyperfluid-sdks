# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_backup_response import ManagedPostgresqlBackupResponse


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlBackupsPage(BaseModel):
    """The `ManagedPostgresqlBackupsPage` object."""

    data: list[ManagedPostgresqlBackupResponse]

    limit: int

    page: int

    total: int
