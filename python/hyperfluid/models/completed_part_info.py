# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CompletedPartInfo(BaseModel):
    """Information about a completed part, used when finalizing multipart upload"""

    e_tag: str
    """ETag returned by S3 after uploading the part"""

    part_number: int
    """Part number (1-indexed as per S3 API)"""


class CompletedPartInfoParam(t.TypedDict):
    """The JSON of :class:`CompletedPartInfo` as a dict, keyed by its JSON names: methods take either."""

    e_tag: str
    """ETag returned by S3 after uploading the part"""

    part_number: int
    """Part number (1-indexed as per S3 API)"""
