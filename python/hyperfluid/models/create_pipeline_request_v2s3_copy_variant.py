# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_s3_copy_pipeline_request import CreateS3CopyPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2s3CopyVariant(BaseModel):
    """S3Copy: S3 source → S3 destination"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_s3_copy_pipeline_request",)

    create_s3_copy_pipeline_request: CreateS3CopyPipelineRequest

    type: t.Literal["s3_copy"] = "s3_copy"
