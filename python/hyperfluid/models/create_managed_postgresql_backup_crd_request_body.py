# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .backup_target_instance import BackupTargetInstance


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlBackupCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlBackupCrdRequestBody` object."""

    target: BackupTargetInstance | None = None
