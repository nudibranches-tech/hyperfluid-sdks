# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .backup_target_instance import (
        BackupTargetInstance,
        BackupTargetInstanceLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlBackupCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlBackupCrdRequestBody` object."""

    target: BackupTargetInstance | BackupTargetInstanceLiteral | None = None


class CreateManagedPostgresqlBackupCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`CreateManagedPostgresqlBackupCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    target: BackupTargetInstance | BackupTargetInstanceLiteral
