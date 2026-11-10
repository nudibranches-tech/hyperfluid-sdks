# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_default_level import VolumeDefaultLevel


@dataclasses.dataclass(kw_only=True)
class VolumeBackendDefault(BaseModel):
    """The backend a volume of the product lands on when the request names none."""

    backend: str

    level: VolumeDefaultLevel
