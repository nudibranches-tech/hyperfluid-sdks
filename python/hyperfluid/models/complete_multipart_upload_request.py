# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .completed_part_info import CompletedPartInfo, CompletedPartInfoParam


@dataclasses.dataclass(kw_only=True)
class CompleteMultipartUploadRequest(BaseModel):
    """The `CompleteMultipartUploadRequest` object."""

    bucket: str
    """Staging bucket (same Harbor) holding the parts."""

    key: str

    parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam]

    upload_id: str


class CompleteMultipartUploadRequestParam(t.TypedDict):
    """The JSON of :class:`CompleteMultipartUploadRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket: str
    """Staging bucket (same Harbor) holding the parts."""

    key: str

    parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam]

    upload_id: str
