# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .managed_postgresql_import_compression import (
        ManagedPostgresqlImportCompression,
    )
    from .managed_postgresql_import_format import ManagedPostgresqlImportFormat


@dataclasses.dataclass(kw_only=True)
class CreateManagedPostgresqlImportCrdRequestBody(BaseModel):
    """The `CreateManagedPostgresqlImportCrdRequestBody` object."""

    bucket_name: str
    """Bucket the file was staged in (one of the instance's harbor's)."""

    format: ManagedPostgresqlImportFormat

    managed_postgresql_user_id: UUID
    """The database user the import runs as. Must be a Ready `editor` of this
    instance: every object the import creates is owned by that role."""

    object_key: str
    """The `object_key` prepare-upload returned."""

    compression: ManagedPostgresqlImportCompression | None | Unset = UNSET
