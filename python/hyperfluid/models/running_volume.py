# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunningVolume(BaseModel):
    """A volume of the app, as read from it."""

    backups: bool
    """Whether anything backs the volume up. A container-app volume has no backup today: always
    false, shown as "Backups: none"."""

    mount_path: str

    name: str

    size: str
