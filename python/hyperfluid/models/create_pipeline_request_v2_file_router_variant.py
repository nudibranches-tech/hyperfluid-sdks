# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_file_router_pipeline_request import CreateFileRouterPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2FileRouterVariant(BaseModel):
    """FileRouter: S3-to-S3 routing based on labels"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_file_router_pipeline_request",)

    create_file_router_pipeline_request: CreateFileRouterPipelineRequest

    type: t.Literal["file_router"] = "file_router"
