# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .decide_step_config import DecideStepConfig, DecideStepConfigParam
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

    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: SharePointSourceConfig | SharePointSourceConfigParam

    type: t.Literal["share_point"] = "share_point"

    decision: DecideStepConfig | DecideStepConfigParam | None | Unset = UNSET

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None | Unset = (
        UNSET
    )


class _CreatePipelineRequestV2SharePointVariantParamRequired(t.TypedDict):
    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: SharePointSourceConfig | SharePointSourceConfigParam

    type: t.Literal["share_point"]


class CreatePipelineRequestV2SharePointVariantParam(
    _CreatePipelineRequestV2SharePointVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2SharePointVariant` as a dict, keyed by its JSON names: methods take either."""

    decision: DecideStepConfig | DecideStepConfigParam | None

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None
