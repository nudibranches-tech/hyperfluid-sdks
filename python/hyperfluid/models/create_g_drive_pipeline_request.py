# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decide_step_config import DecideStepConfig
    from .external_s3_bucket import ExternalS3Bucket
    from .g_drive_extraction_config import GDriveExtractionConfig
    from .g_drive_source_config import GDriveSourceConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateGDrivePipelineRequest(BaseModel):
    """The `CreateGDrivePipelineRequest` object."""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata

    source: GDriveSourceConfig

    bucket_name: str | None = None
    """Name of the destination bucket (must be Ready). Exactly one of `bucket_name` and
    `external_destination` is required."""

    decision: DecideStepConfig | None = None

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | None = None

    extraction: GDriveExtractionConfig | None = None
