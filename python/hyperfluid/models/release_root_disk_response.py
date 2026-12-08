# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ReleaseRootDiskResponse(BaseModel):
    """The `ReleaseRootDiskResponse` object."""

    volume_name: str
    """The volume that now holds the root disk. It becomes `Available` once
    the operator has handed the disk over (seconds after the write)."""
