# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_share_point_pipeline_request import CreateSharePointPipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2SharePointVariant(BaseModel):
    """SharePoint: download files from a SharePoint document library into S3"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_share_point_pipeline_request",)

    create_share_point_pipeline_request: CreateSharePointPipelineRequest

    type: t.Literal["share_point"] = "share_point"
