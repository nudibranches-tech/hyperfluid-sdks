# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_copy_pipeline_request import CreateCopyPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2CopyVariant(BaseModel):
    """Copy: Import API source → S3 destination"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_copy_pipeline_request",)

    create_copy_pipeline_request: CreateCopyPipelineRequest

    type: t.Literal["copy"] = "copy"
