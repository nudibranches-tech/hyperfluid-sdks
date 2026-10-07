# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class FileSorterDestinationConfig(BaseModel):
    """FileSorter destination configuration (S3 bucket for sorted files)"""

    base_prefix: str | None | Unset = UNSET
    """Base prefix for sorted files"""

    data_container_id: UUID | None | Unset = UNSET
    """Data Container ID for the destination bucket (null = use source bucket)"""
