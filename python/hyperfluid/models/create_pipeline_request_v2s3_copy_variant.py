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
    from .copy_s3_source_config import CopyS3SourceConfig, CopyS3SourceConfigParam
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2s3CopyVariant(BaseModel):
    """S3Copy: S3 source → S3 destination"""

    destination: CopyDestinationConfig | CopyDestinationConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: CopyS3SourceConfig | CopyS3SourceConfigParam

    type: t.Literal["s3_copy"] = "s3_copy"


class CreatePipelineRequestV2s3CopyVariantParam(t.TypedDict):
    """The JSON of :class:`CreatePipelineRequestV2s3CopyVariant` as a dict, keyed by its JSON names: methods take either."""

    destination: CopyDestinationConfig | CopyDestinationConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    source: CopyS3SourceConfig | CopyS3SourceConfigParam

    type: t.Literal["s3_copy"]
