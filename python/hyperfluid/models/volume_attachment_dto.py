# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .hf_volume_attachment_state import HfVolumeAttachmentState


@dataclasses.dataclass(kw_only=True)
class VolumeAttachmentDto(BaseModel):
    """The virtual machine that holds a volume."""

    state: HfVolumeAttachmentState

    virtual_machine_name: str

    virtual_machine_id: UUID | None = None
