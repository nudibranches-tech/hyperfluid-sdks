# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .update_share_point_pipeline_request import UpdateSharePointPipelineRequest


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestSharePointVariant(BaseModel):
    """SharePoint: update the site, library, folder, Entra ID credential or
    destination of an existing connector."""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("update_share_point_pipeline_request",)

    update_share_point_pipeline_request: UpdateSharePointPipelineRequest

    type: t.Literal["share_point"] = "share_point"
