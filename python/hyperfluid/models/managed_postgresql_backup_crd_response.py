# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlBackupCrdResponse(BaseModel):
    """The `ManagedPostgresqlBackupCrdResponse` object."""

    cluster_name: str

    method: str

    backup_id: str | None = None

    backup_name: str | None = None

    cnpg_backup_name: str | None = None

    error: str | None = None

    phase: str | None = None

    started_at: str | None = None

    stopped_at: str | None = None

    target: str | None = None
