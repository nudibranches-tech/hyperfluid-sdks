# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .create_g_drive_pipeline_request import CreateGDrivePipelineRequest


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2gDriveVariant(BaseModel):
    """GDrive: download files from GDrive and load into S3"""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("create_g_drive_pipeline_request",)

    create_g_drive_pipeline_request: CreateGDrivePipelineRequest

    type: t.Literal["g_drive"] = "g_drive"
