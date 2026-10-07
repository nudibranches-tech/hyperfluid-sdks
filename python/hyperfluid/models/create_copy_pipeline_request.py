# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .copy_destination_config import CopyDestinationConfig
    from .copy_source_config import CopySourceConfig
    from .pipeline_metadata import PipelineMetadata


@dataclasses.dataclass(kw_only=True)
class CreateCopyPipelineRequest(BaseModel):
    """Copy pipeline request: Import API source → S3 destination"""

    destination: CopyDestinationConfig

    pipeline: PipelineMetadata

    source: CopySourceConfig
