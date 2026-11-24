# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_lifecycle_action import VolumeLifecycleAction


@dataclasses.dataclass(kw_only=True)
class VolumeLifecycleLog(BaseModel):
    """Audit payload for a volume lifecycle change made through the console. The
    virtual machine fields are set for `attached` and `detached` only, the
    sizes for `created` (`size_gib`) and `resized` (both)."""

    action: VolumeLifecycleAction

    actor: str
    """The principal behind the change as `<kind>:<console id>`
    (`user:<uuid>`, `service_account:<uuid>`), the way a service link names
    its creator."""

    harbor_id: UUID

    organization_id: UUID

    volume_id: UUID

    volume_name: str

    previous_size_gib: int | None = None

    size_gib: int | None = None

    virtual_machine_id: UUID | None = None

    virtual_machine_name: str | None = None
