# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .placement_source import PlacementSource


@dataclasses.dataclass(kw_only=True)
class WorkloadPlacementGroupRef(BaseModel):
    """One end of a placement: a group, named for the tenant."""

    group: str
    """The group id; `shared-pool` for the shared pool."""

    shared_pool: bool
    """Whether this is the built-in shared pool (D7)."""

    source: PlacementSource

    display_name: str | None = None
    """The group's name, as the platform administrator wrote it. `None` for
    the shared pool (the console names it from its translations) and for a
    group that no longer exists."""
