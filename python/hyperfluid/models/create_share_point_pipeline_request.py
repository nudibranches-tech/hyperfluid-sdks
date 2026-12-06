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
    from .pipeline_metadata import PipelineMetadata
    from .share_point_source_config import SharePointSourceConfig


@dataclasses.dataclass(kw_only=True)
class CreateSharePointPipelineRequest(BaseModel):
    """Create a SharePoint connector: copy files from a SharePoint document library
    into an S3 bucket, optionally extracting their text into an Iceberg table.

    The extraction block is [`GDriveExtractionConfig`], reused rather than
    copied. Nothing in it is specific to Google Drive — it is "the extraction
    step a file connector appends", with the same two variants and the same OCR
    configuration — and the name lags for the reason [`api_key::ApiKey`]'s does:
    renaming it would churn the OpenAPI schema, the generated console client and
    the CLI's progenitor types for no behavioural gain."""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata

    source: SharePointSourceConfig

    bucket_name: str | None = None
    """HFBucket CRD name (must be Ready). Exactly one of `bucket_name` and
    `external_destination` is required."""

    decision: DecideStepConfig | None = None

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | None = None

    extraction: GDriveExtractionConfig | None = None
