# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .completed_part_info import CompletedPartInfo


@dataclasses.dataclass(kw_only=True)
class CompleteManagedPostgresqlImportUploadRequestBody(BaseModel):
    """The `CompleteManagedPostgresqlImportUploadRequestBody` object."""

    bucket_name: str

    object_key: str
    """The `object_key` prepare-upload returned."""

    parts: list[CompletedPartInfo]

    upload_id: str
