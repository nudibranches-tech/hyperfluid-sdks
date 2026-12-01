# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .effective_volume_backend import EffectiveVolumeBackend
    from .hf_volume_phase import HfVolumePhase
    from .volume_attachment_dto import VolumeAttachmentDto


@dataclasses.dataclass(kw_only=True)
class VolumeResponse(BaseModel):
    """The `VolumeResponse` object."""

    conditions: t.Any
    """The conditions the operator last reported."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    phase: HfVolumePhase

    size_gib: int
    """The size the volume was created or last grown to, in GiB."""

    updated_at: datetime

    attachment: VolumeAttachmentDto | None = None

    capacity_bytes: int | None = None
    """Usable capacity of the claim in bytes, once the claim is bound."""

    description: str | None = None

    effective_volume_backend: EffectiveVolumeBackend | None = None

    expandable: bool | None = None
    """Whether the volume's storage class can grow a bound claim. Absent
    until the operator has found out."""

    volume_backup_enabled: bool | None = None
    """Whether the volume is backed up (`spec.volumeBackup`). Set by the single-volume read
    and the patch only; `null` in lists or when the resource could not be read."""

    volume_backup_target: str | None = None
    """The backup target (its name) the volume's points go to, `null` for the platform's."""
