# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .update_g_drive_pipeline_request import UpdateGDrivePipelineRequest


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestGDriveVariant(BaseModel):
    """GDrive: update the service account, shared drive, folder or
    destination of an existing connector."""

    _FLATTENED: t.ClassVar[tuple[str, ...]] = ("update_g_drive_pipeline_request",)

    update_g_drive_pipeline_request: UpdateGDrivePipelineRequest

    type: t.Literal["g_drive"] = "g_drive"
