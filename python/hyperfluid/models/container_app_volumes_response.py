# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .container_app_volume_usage_dto import ContainerAppVolumeUsageDto


@dataclasses.dataclass(kw_only=True)
class ContainerAppVolumesResponse(BaseModel):
    """The persistent volumes of a container app, one entry per
    `spec.persistence` entry in spec order — an app without persistence gets
    an empty list, not an error."""

    resource_id: str

    volumes: list[ContainerAppVolumeUsageDto]
