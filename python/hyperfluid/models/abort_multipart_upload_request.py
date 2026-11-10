# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AbortMultipartUploadRequest(BaseModel):
    """The `AbortMultipartUploadRequest` object."""

    bucket: str

    key: str

    upload_id: str


class AbortMultipartUploadRequestParam(t.TypedDict):
    """The JSON of :class:`AbortMultipartUploadRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket: str

    key: str

    upload_id: str
