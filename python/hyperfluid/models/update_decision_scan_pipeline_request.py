# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decide_sensitivity import DecideSensitivity
    from .metadata_storage_config import MetadataStorageConfig
    from .system_one_question import SystemOneQuestion


@dataclasses.dataclass(kw_only=True)
class UpdateDecisionScanPipelineRequest(BaseModel):
    """Edit a DecisionScan pipeline."""

    questions: dict[str, SystemOneQuestion]

    source: MetadataStorageConfig

    url: str

    max_duration_minutes: int | None = None

    sample_rows: int | None = None

    schedule: str | None = None

    sensitivity: DecideSensitivity | None = None
