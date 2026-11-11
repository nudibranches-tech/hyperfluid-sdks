# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decide_sensitivity import DecideSensitivity
    from .metadata_storage_config import MetadataStorageConfig
    from .pipeline_metadata import PipelineMetadata
    from .system_one_question import SystemOneQuestion


@dataclasses.dataclass(kw_only=True)
class CreateDecisionScanPipelineRequest(BaseModel):
    """A `DecisionScan` pipeline: one self-contained columns-mode decide step over
    an Iceberg table, writing column labels and raising the table's sensitivity."""

    pipeline: PipelineMetadata

    questions: dict[str, SystemOneQuestion]
    """System One questions keyed by question id `[a-z0-9_]{1,32}`."""

    source: MetadataStorageConfig

    url: str
    """Per-model gateway URL, as in [`DecideStepConfig::url`]."""

    sample_rows: int | None = None
    """Sampled values per column (absent means 20, at most 200)."""

    sensitivity: DecideSensitivity | None = None
