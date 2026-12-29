# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .completed_part_info import CompletedPartInfo, CompletedPartInfoParam


@dataclasses.dataclass(kw_only=True)
class CompleteMultipartUploadRequest(BaseModel):
    """The `CompleteMultipartUploadRequest` object."""

    key: str

    parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam]

    upload_id: str

    bucket: str | None | Unset = UNSET
    """Staging bucket (same Harbor) holding the parts; absent for transit."""


class _CompleteMultipartUploadRequestParamRequired(t.TypedDict):
    key: str

    parts: t.Sequence[CompletedPartInfo | CompletedPartInfoParam]

    upload_id: str


class CompleteMultipartUploadRequestParam(
    _CompleteMultipartUploadRequestParamRequired, total=False
):
    """The JSON of :class:`CompleteMultipartUploadRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket: str | None
    """Staging bucket (same Harbor) holding the parts; absent for transit."""
