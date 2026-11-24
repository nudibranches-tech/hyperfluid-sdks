# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_lifecycle_log import VolumeLifecycleLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventVolumeLifecycleVariant(BaseModel):
    """A tenant volume was created, resized, attached to or detached from a
    virtual machine, or deleted (ADR-0060 D-K). The decision log records
    who called which route; this records what happened to the data."""

    data: VolumeLifecycleLog

    type: t.Literal["volume_lifecycle"] = "volume_lifecycle"
