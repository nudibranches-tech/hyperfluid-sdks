# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .multipart_part_url import MultipartPartUrl


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportUploadMultipartVariant(BaseModel):
    """`PUT` each `part_size` slice to its part URL, then call
    complete-multipart with the returned ETags (or abort-multipart)."""

    part_size: int

    part_urls: list[MultipartPartUrl]

    upload_id: str

    upload_type: t.Literal["multipart"] = "multipart"
