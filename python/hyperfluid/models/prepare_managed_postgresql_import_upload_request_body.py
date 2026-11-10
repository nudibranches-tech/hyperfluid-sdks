# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrepareManagedPostgresqlImportUploadRequestBody(BaseModel):
    """The `PrepareManagedPostgresqlImportUploadRequestBody` object."""

    bucket_name: str
    """One of the instance's harbor's buckets, where the file is staged."""

    file_name: str
    """Name of the file being uploaded. Sanitised server-side: the returned
    `file_name` is what the object key actually carries."""

    size_bytes: int
    """Exact size of the file in bytes (at most 2 GiB). Decides between a
    single PUT and a multipart upload."""


class PrepareManagedPostgresqlImportUploadRequestBodyParam(t.TypedDict):
    """The JSON of :class:`PrepareManagedPostgresqlImportUploadRequestBody` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str
    """One of the instance's harbor's buckets, where the file is staged."""

    file_name: str
    """Name of the file being uploaded. Sanitised server-side: the returned
    `file_name` is what the object key actually carries."""

    size_bytes: int
    """Exact size of the file in bytes (at most 2 GiB). Decides between a
    single PUT and a multipart upload."""
