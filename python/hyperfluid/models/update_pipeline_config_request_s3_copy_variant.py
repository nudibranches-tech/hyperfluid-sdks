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


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestS3CopyVariant(BaseModel):
    """The `UpdatePipelineConfigRequestS3CopyVariant` object."""

    destination: CopyDestinationConfig

    source: CopyS3SourceConfig

    type: t.Literal["s3_copy"] = "s3_copy"

    max_duration_minutes: int | None = None

    schedule: str | None = None


class _UpdatePipelineConfigRequestS3CopyVariantParamRequired(t.TypedDict):
    destination: CopyDestinationConfig | CopyDestinationConfigParam

    source: CopyS3SourceConfig | CopyS3SourceConfigParam

    type: t.Literal["s3_copy"]


class UpdatePipelineConfigRequestS3CopyVariantParam(
    _UpdatePipelineConfigRequestS3CopyVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestS3CopyVariant` as a dict, keyed by its JSON names: methods take either."""

    max_duration_minutes: int | None

    schedule: str | None
