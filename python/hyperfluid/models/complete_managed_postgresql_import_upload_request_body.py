# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .completed_part_info import CompletedPartInfo, CompletedPartInfoParam


@dataclasses.dataclass(kw_only=True)
class CompleteManagedPostgresqlImportUploadRequestBody(BaseModel):
    """The `CompleteManagedPostgresqlImportUploadRequestBody` object."""

    bucket_name: str

    object_key: str
    """The `object_key` prepare-upload returned."""

    parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam]

    upload_id: str


class CompleteManagedPostgresqlImportUploadRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CompleteManagedPostgresqlImportUploadRequestBody` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str

    object_key: str
    """The `object_key` prepare-upload returned."""

    parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam]

    upload_id: str
