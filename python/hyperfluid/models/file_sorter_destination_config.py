# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileSorterDestinationConfig(BaseModel):
    """FileSorter destination configuration (S3 bucket for sorted files)"""

    base_prefix: str | None = None
    """Base prefix for sorted files"""

    data_container_id: UUID | None = None
    """Data Container ID for the destination bucket (null = use source bucket)"""


class FileSorterDestinationConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`FileSorterDestinationConfig` as a dict, keyed by its JSON names: methods take either."""

    base_prefix: str | None
    """Base prefix for sorted files"""

    data_container_id: UUID | None
    """Data Container ID for the destination bucket (null = use source bucket)"""
