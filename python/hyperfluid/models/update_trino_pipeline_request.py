# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig
    from .decide_step_config import DecideStepConfig
    from .file_sorter_source_config import FileSorterSourceConfig
    from .metadata_storage_config import MetadataStorageConfig
    from .ocr_provider_config import OcrProviderConfig
    from .pipeline_type import PipelineType


@dataclasses.dataclass(kw_only=True)
class UpdateTrinoPipelineRequest(BaseModel):
    """Edit a Trino pipeline (Markitdown, HephaistosPdfeed, Labelizer, Omnifeed)."""

    metadata_storage: MetadataStorageConfig

    pipeline_type: PipelineType

    source: FileSorterSourceConfig

    classification: ClassificationConfig | None = None

    decision: DecideStepConfig | None = None

    max_duration_minutes: int | None = None
    """Run budget in minutes; absent means "derive it from the schedule"."""

    ocr_provider: OcrProviderConfig | None = None

    schedule: str | None = None
    """New cron expression or `"one_off"`; omit to keep the schedule."""

    split_by_page: bool | None = None
