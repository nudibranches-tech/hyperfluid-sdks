# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResourceOverviewResponse(BaseModel):
    """One line of the org overview: the total across the organization plus the
    slugs of the harbors that hold at least one. `harbors` is empty and
    `is_org_wide` is `true` for resources that are not harbor-scoped (pipelines,
    dashboards, model servings) — their list pages are org-wide, so the home
    card links into the currently selected harbor."""

    count: int
    """Total across the organization."""

    harbors: list[str]
    """Distinct slugs of the harbors holding at least one (empty when org-wide)."""

    is_org_wide: bool
    """`true` for org-wide resources with no harbor association."""
