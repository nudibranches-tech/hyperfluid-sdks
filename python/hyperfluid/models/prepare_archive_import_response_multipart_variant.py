# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .multipart_part_url import MultipartPartUrl


@dataclasses.dataclass(kw_only=True)
class PrepareArchiveImportResponseMultipartVariant(BaseModel):
    """Multipart upload for large files."""

    bucket: str

    file_path: str

    key: str

    part_size: int

    part_urls: list[MultipartPartUrl]

    upload_id: str

    upload_type: t.Literal["multipart"] = "multipart"
