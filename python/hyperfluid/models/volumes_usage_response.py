# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_fill_dto import VolumeFillDto


@dataclasses.dataclass(kw_only=True)
class VolumesUsageResponse(BaseModel):
    """Current fill of every volume of an environment."""

    harbor_id: UUID

    volumes: list[VolumeFillDto]
    """One entry per volume the kubelet reported in the last minutes, by
    name. A volume that is absent has no recent figure (not attached, or
    its node serves no stats)."""
