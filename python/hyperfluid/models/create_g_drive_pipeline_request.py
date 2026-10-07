# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .g_drive_extraction_config import GDriveExtractionConfig
    from .g_drive_source_config import GDriveSourceConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateGDrivePipelineRequest(BaseModel):
    """The `CreateGDrivePipelineRequest` object."""

    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata

    source: GDriveSourceConfig

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    extraction: GDriveExtractionConfig | None | Unset = UNSET
