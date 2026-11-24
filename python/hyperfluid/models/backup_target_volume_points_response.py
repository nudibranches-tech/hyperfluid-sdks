# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BackupTargetVolumePointsResponse(BaseModel):
    """The `BackupTargetVolumePointsResponse` object."""

    restorable_points: int
    """Completed volume restore points kept on this target, of every app and workstation of the
    environment. Deleting the target makes them unrestorable from Hyperfluid; they stay in the
    bucket."""
