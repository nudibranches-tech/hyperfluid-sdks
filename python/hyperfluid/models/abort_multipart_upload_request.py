# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AbortMultipartUploadRequest(BaseModel):
    """The `AbortMultipartUploadRequest` object."""

    key: str

    upload_id: str

    bucket: str | None | Unset = UNSET
    """Staging bucket (same Harbor) holding the parts; absent for transit."""


class _AbortMultipartUploadRequestParamRequired(t.TypedDict):
    key: str

    upload_id: str


class AbortMultipartUploadRequestParam(
    _AbortMultipartUploadRequestParamRequired, total=False
):
    """The JSON of :class:`AbortMultipartUploadRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket: str | None
    """Staging bucket (same Harbor) holding the parts; absent for transit."""
