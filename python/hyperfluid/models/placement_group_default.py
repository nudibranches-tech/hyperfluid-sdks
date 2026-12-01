# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .placement_source import PlacementSource


@dataclasses.dataclass(kw_only=True)
class PlacementGroupDefault(BaseModel):
    """The default a new workload of a product gets, and the level it comes from."""

    group: str
    """The group id (`shared-pool` included)."""

    source: PlacementSource
