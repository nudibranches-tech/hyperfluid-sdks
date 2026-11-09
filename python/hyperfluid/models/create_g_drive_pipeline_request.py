# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decide_step_config import DecideStepConfig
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

    decision: DecideStepConfig | None = None

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""

    extraction: GDriveExtractionConfig | None = None
