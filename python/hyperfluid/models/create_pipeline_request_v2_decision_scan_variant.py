# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .decide_sensitivity import DecideSensitivity, DecideSensitivityParam
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam
    from .system_one_question import SystemOneQuestion, SystemOneQuestionParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2DecisionScanVariant(BaseModel):
    """DecisionScan: label an Iceberg table's columns with a decision model and
    raise its sensitivity level (#5186)"""

    pipeline: PipelineMetadata | PipelineMetadataParam

    questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam]
    """System One questions keyed by question id `[a-z0-9_]{1,32}`."""

    source: MetadataStorageConfig | MetadataStorageConfigParam

    url: str
    """Per-model gateway URL, as in [`DecideStepConfig::url`]."""

    type: t.Literal["decision_scan"] = "decision_scan"

    sample_rows: int | None | Unset = UNSET
    """Sampled values per column (absent means 20, at most 200)."""

    sensitivity: DecideSensitivity | DecideSensitivityParam | None | Unset = UNSET


class _CreatePipelineRequestV2DecisionScanVariantParamRequired(t.TypedDict):
    pipeline: PipelineMetadata | PipelineMetadataParam

    questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam]
    """System One questions keyed by question id `[a-z0-9_]{1,32}`."""

    source: MetadataStorageConfig | MetadataStorageConfigParam

    url: str
    """Per-model gateway URL, as in [`DecideStepConfig::url`]."""

    type: t.Literal["decision_scan"]


class CreatePipelineRequestV2DecisionScanVariantParam(
    _CreatePipelineRequestV2DecisionScanVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2DecisionScanVariant` as a dict, keyed by its JSON names: methods take either."""

    sample_rows: int | None
    """Sampled values per column (absent means 20, at most 200)."""

    sensitivity: DecideSensitivity | DecideSensitivityParam | None
