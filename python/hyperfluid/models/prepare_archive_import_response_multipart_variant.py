# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .multipart_part_url import MultipartPartUrl


@dataclasses.dataclass(kw_only=True)
class PrepareArchiveImportResponseMultipartVariant(BaseModel):
    """Multipart upload for large files."""

    file_path: str

    key: str

    part_size: int

    part_urls: list[MultipartPartUrl]

    upload_id: str

    upload_type: t.Literal["multipart"] = "multipart"

    bucket: str | None = None
    """The explicit staging bucket; absent for a transit upload, in which
    case complete and abort omit it too."""

    upload_operation_id: UUID | None = None
    """The transit upload reservation `archive-import` names."""
