# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PlacementGroupOption(BaseModel):
    """One placement a tenant may choose."""

    id: str
    """The id a create or an edit sends as `placement_group`; `shared-pool`
    for the shared pool."""

    is_default: bool
    """What a new workload of the asked product gets when the tenant chooses
    nothing. Always `false` without a product."""

    machine_count: int
    """Machines a workload placed there can land on (overlapping and closed
    machines left out, D2, D14)."""

    shared_pool: bool
    """Whether this option is the built-in shared pool (D7)."""

    zone_count: int
    """Distinct zones among those machines."""

    description: str | None = None
    """Written by the platform administrator, shown as is. `None` for the
    shared pool."""

    display_name: str | None = None
    """Written by the platform administrator. `None` for the shared pool,
    whose name the console takes from its translations."""
