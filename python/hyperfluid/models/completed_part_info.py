# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CompletedPartInfo(BaseModel):
    """Information about a completed part, used when finalizing multipart upload"""

    e_tag: str
    """ETag returned by S3 after uploading the part"""

    part_number: int
    """Part number (1-indexed as per S3 API)"""
