# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig, ClassificationConfigParam
    from .decide_step_config import DecideStepConfig, DecideStepConfigParam
    from .file_sorter_source_config import (
        FileSorterSourceConfig,
        FileSorterSourceConfigParam,
    )
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .ocr_provider_config import OcrProviderConfig, OcrProviderConfigParam
    from .pipeline_type import PipelineType, PipelineTypeLiteral


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestTrinoVariant(BaseModel):
    """Trino pipelines: Markitdown, HephaistosPdfeed, Labelizer, Omnifeed."""

    metadata_storage: MetadataStorageConfig

    pipeline_type: PipelineType

    source: FileSorterSourceConfig

    type: t.Literal["trino"] = "trino"

    classification: ClassificationConfig | None = None

    decision: DecideStepConfig | None = None

    max_duration_minutes: int | None = None
    """Run budget in minutes; absent means "derive it from the schedule"."""

    ocr_provider: OcrProviderConfig | None = None

    schedule: str | None = None
    """New cron expression or `"one_off"`; omit to keep the schedule."""

    split_by_page: bool | None = None


class _UpdatePipelineConfigRequestTrinoVariantParamRequired(t.TypedDict):
    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline_type: PipelineType | PipelineTypeLiteral

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["trino"]


class UpdatePipelineConfigRequestTrinoVariantParam(
    _UpdatePipelineConfigRequestTrinoVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestTrinoVariant` as a dict, keyed by its JSON names: methods take either."""

    classification: ClassificationConfig | ClassificationConfigParam | None

    decision: DecideStepConfig | DecideStepConfigParam | None

    max_duration_minutes: int | None
    """Run budget in minutes; absent means "derive it from the schedule"."""

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None

    schedule: str | None
    """New cron expression or `"one_off"`; omit to keep the schedule."""

    split_by_page: bool
