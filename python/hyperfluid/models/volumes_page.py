# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_response import VolumeResponse


@dataclasses.dataclass(kw_only=True)
class VolumesPage(BaseModel):
    """One page of volumes, plus the total matching the same filters so the
    console can render a page count."""

    data: list[VolumeResponse]

    limit: int

    page: int

    total: int
    """Rows matching the filters across every page."""
