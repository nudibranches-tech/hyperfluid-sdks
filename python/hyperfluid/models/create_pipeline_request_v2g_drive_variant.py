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
    from .g_drive_source_config import GDriveSourceConfig, GDriveSourceConfigParam
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2gDriveVariant(BaseModel):
    """GDrive: download files from GDrive and load into S3"""

    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: GDriveSourceConfig | GDriveSourceConfigParam

    type: t.Literal["g_drive"] = "g_drive"

    decision: DecideStepConfig | DecideStepConfigParam | None | Unset = UNSET

    destination_prefix: str | None | Unset = UNSET
    """Optional prefix path within the destination bucket"""

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None | Unset = (
        UNSET
    )


class _CreatePipelineRequestV2gDriveVariantParamRequired(t.TypedDict):
    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the destination bucket"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: GDriveSourceConfig | GDriveSourceConfigParam

    type: t.Literal["g_drive"]


class CreatePipelineRequestV2gDriveVariantParam(
    _CreatePipelineRequestV2gDriveVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2gDriveVariant` as a dict, keyed by its JSON names: methods take either."""

    decision: DecideStepConfig | DecideStepConfigParam | None

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""

    extraction: GDriveExtractionConfig | GDriveExtractionConfigParam | None
