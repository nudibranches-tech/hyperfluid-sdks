# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UploadManagedPostgresqlImportResponse(BaseModel):
    """The `UploadManagedPostgresqlImportResponse` object."""

    bucket_name: str

    file_name: str
    """The sanitised file name the key ends with."""

    object_key: str
    """Key to pass as `object_key` when creating the import."""

    size_bytes: int
    """Bytes written, equal to the declared `size_bytes`."""

    etag: str | None = None
    """ETag of the stored object."""
