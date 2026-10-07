# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CopyS3SourceConfigDataContainerVariant(BaseModel):
    """Legacy path: resolve via DataContainerBucket UUID."""

    data_container_id: UUID
    """Data Container ID for the source S3 bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"] = "data_container"

    source_prefix: str | None | Unset = UNSET
    """Optional prefix to filter source files (stripped during copy)"""
