# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AbortManagedPostgresqlImportUploadRequestBody(BaseModel):
    """The `AbortManagedPostgresqlImportUploadRequestBody` object."""

    bucket_name: str

    object_key: str
    """The `object_key` prepare-upload returned."""

    upload_id: str


class AbortManagedPostgresqlImportUploadRequestBodyParam(t.TypedDict):
    """The JSON of :class:`AbortManagedPostgresqlImportUploadRequestBody` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str

    object_key: str
    """The `object_key` prepare-upload returned."""

    upload_id: str
