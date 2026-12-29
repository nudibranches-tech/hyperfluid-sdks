# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .decide_step_config import DecideStepConfig, DecideStepConfigParam
    from .external_s3_bucket import ExternalS3Bucket, ExternalS3BucketParam
    from .g_drive_extraction_config import (
        GDriveExtractionConfig,
        GDriveExtractionConfigParam,
    )
    from .g_drive_source_config import GDriveSourceConfig, GDriveSourceConfigParam
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2gDriveVariant(BaseModel):
    """GDrive: download files from GDrive and load into S3"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: GDriveSourceConfig | GDriveSourceConfigParam

    type: t.Literal["g_drive"] = "g_drive"

    bucket_name: str | None | Unset = UNSET
    """Name of the destination bucket (must be Ready). Exactly one of `bucket_name` and
    `external_destination` is required."""

    decision: DecideStepConfig | DecideStepConfigParam | None | Unset = UNSET

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | ExternalS3BucketParam | None | Unset = (
        UNSET
    )

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None | Unset = (
        UNSET
    )


class _CreatePipelineRequestV2gDriveVariantParamRequired(t.TypedDict):
    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: GDriveSourceConfig | GDriveSourceConfigParam

    type: t.Literal["g_drive"]


class CreatePipelineRequestV2gDriveVariantParam(
    _CreatePipelineRequestV2gDriveVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2gDriveVariant` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str | None
    """Name of the destination bucket (must be Ready). Exactly one of `bucket_name` and
    `external_destination` is required."""

    decision: DecideStepConfig | DecideStepConfigParam | None

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | ExternalS3BucketParam | None

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None
