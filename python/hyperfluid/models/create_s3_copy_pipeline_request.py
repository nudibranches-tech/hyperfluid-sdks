# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .copy_destination_config import CopyDestinationConfig
    from .copy_s3_source_config import CopyS3SourceConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateS3CopyPipelineRequest(BaseModel):
    """S3-to-S3 copy pipeline request"""

    destination: CopyDestinationConfig

    pipeline: PipelineMetadata

    source: CopyS3SourceConfig
