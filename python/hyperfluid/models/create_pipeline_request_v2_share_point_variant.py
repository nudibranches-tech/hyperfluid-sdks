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
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam
    from .share_point_source_config import (
        SharePointSourceConfig,
        SharePointSourceConfigParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2SharePointVariant(BaseModel):
    """SharePoint: download files from a SharePoint document library into S3"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: SharePointSourceConfig | SharePointSourceConfigParam

    type: t.Literal["share_point"] = "share_point"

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


class _CreatePipelineRequestV2SharePointVariantParamRequired(t.TypedDict):
    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: SharePointSourceConfig | SharePointSourceConfigParam

    type: t.Literal["share_point"]


class CreatePipelineRequestV2SharePointVariantParam(
    _CreatePipelineRequestV2SharePointVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2SharePointVariant` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str | None
    """Name of the destination bucket (must be Ready). Exactly one of `bucket_name` and
    `external_destination` is required."""

    decision: DecideStepConfig | DecideStepConfigParam | None

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    external_destination: ExternalS3Bucket | ExternalS3BucketParam | None

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None
