# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CephZoneResponse(BaseModel):
    """The `CephZoneResponse` object."""

    id: str
    """Stable identifier for this zone"""

    name: str
    """Display name of the zone"""

    description: str | None = None
    """Human-readable description"""
