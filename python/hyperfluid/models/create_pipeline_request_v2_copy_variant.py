# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .copy_destination_config import (
        CopyDestinationConfig,
        CopyDestinationConfigParam,
    )
    from .copy_source_config import CopySourceConfig, CopySourceConfigParam
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2CopyVariant(BaseModel):
    """Copy: Import API source → S3 destination"""

    destination: CopyDestinationConfig | CopyDestinationConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: CopySourceConfig | CopySourceConfigParam

    type: t.Literal["copy"] = "copy"


class CreatePipelineRequestV2CopyVariantParam(t.TypedDict):
    """The JSON of :class:`CreatePipelineRequestV2CopyVariant` as a dict, keyed by its JSON names: methods take either."""

    destination: CopyDestinationConfig | CopyDestinationConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: CopySourceConfig | CopySourceConfigParam

    type: t.Literal["copy"]
