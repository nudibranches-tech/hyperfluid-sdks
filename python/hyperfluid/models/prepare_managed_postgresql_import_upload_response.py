# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_import_upload import ManagedPostgresqlImportUpload


@dataclasses.dataclass(kw_only=True)
class PrepareManagedPostgresqlImportUploadResponse(BaseModel):
    """The `PrepareManagedPostgresqlImportUploadResponse` object."""

    bucket_name: str

    expires_at: datetime
    """When the upload URLs stop working."""

    file_name: str
    """The sanitised file name the key ends with."""

    object_key: str
    """Key to pass as `object_key` when creating the import."""

    upload: ManagedPostgresqlImportUpload
