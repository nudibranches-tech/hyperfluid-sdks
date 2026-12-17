# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .copy_destination_config import CopyDestinationConfig
    from .copy_s3_source_config import CopyS3SourceConfig


@dataclasses.dataclass(kw_only=True)
class UpdateS3CopyPipelineRequest(BaseModel):
    """Edit an S3-to-S3 copy pipeline."""

    destination: CopyDestinationConfig

    source: CopyS3SourceConfig

    max_duration_minutes: int | None = None

    schedule: str | None = None
