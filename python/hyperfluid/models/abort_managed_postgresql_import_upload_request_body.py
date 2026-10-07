# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AbortManagedPostgresqlImportUploadRequestBody(BaseModel):
    """The `AbortManagedPostgresqlImportUploadRequestBody` object."""

    bucket_name: str

    object_key: str
    """The `object_key` prepare-upload returned."""

    upload_id: str
