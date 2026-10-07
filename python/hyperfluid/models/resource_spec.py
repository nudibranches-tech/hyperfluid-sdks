# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ResourceSpec(BaseModel):
    """CPU / memory quantity for a single resource axis (e.g. "500m", "256Mi")."""

    cpu: str | None | Unset = UNSET
    """CPU quantity (e.g. "250m", "1")"""

    memory: str | None | Unset = UNSET
    """Memory quantity (e.g. "128Mi", "1Gi")"""
