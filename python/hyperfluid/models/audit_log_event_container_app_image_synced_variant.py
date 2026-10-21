# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .container_app_image_synced_log import ContainerAppImageSyncedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventContainerAppImageSyncedVariant(BaseModel):
    """A ContainerApp's Git source resolved a new image and rolled it out
    (ADR-0052 §7): pushing to the tracked branch or tag is deploy access, so
    every such change is attributed to the commit and its author."""

    data: ContainerAppImageSyncedLog

    type: t.Literal["container_app_image_synced"] = "container_app_image_synced"
