# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decide_sensitivity import DecideSensitivity, DecideSensitivityParam
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .system_one_question import SystemOneQuestion, SystemOneQuestionParam


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestDecisionScanVariant(BaseModel):
    """The `UpdatePipelineConfigRequestDecisionScanVariant` object."""

    questions: dict[str, SystemOneQuestion]

    source: MetadataStorageConfig

    url: str

    type: t.Literal["decision_scan"] = "decision_scan"

    max_duration_minutes: int | None = None

    sample_rows: int | None = None

    schedule: str | None = None

    sensitivity: DecideSensitivity | None = None


class _UpdatePipelineConfigRequestDecisionScanVariantParamRequired(t.TypedDict):
    questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam]

    source: MetadataStorageConfig | MetadataStorageConfigParam

    url: str

    type: t.Literal["decision_scan"]


class UpdatePipelineConfigRequestDecisionScanVariantParam(
    _UpdatePipelineConfigRequestDecisionScanVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestDecisionScanVariant` as a dict, keyed by its JSON names: methods take either."""

    max_duration_minutes: int | None

    sample_rows: int | None

    schedule: str | None

    sensitivity: DecideSensitivity | DecideSensitivityParam | None
