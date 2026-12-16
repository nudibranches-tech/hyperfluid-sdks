# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .attention_item import AttentionItem
    from .environment import Environment
    from .kind_count import KindCount
    from .recent_item import RecentItem


@dataclasses.dataclass(kw_only=True)
class OrgHomeResponse(BaseModel):
    """What the org home shows, for the calling member only."""

    attention: list[AttentionItem]
    """Failing, or in progress for over 30 minutes: counted from creation while a resource created in the last 24 hours is still being created, otherwise from the phase start where the kind records one; failing first, then the most recent phase, at most 20."""

    attention_total: int
    """Every resource that is failing or in progress too long, not capped at the 20 listed."""

    counts: list[KindCount]

    created_this_week: int
    """Resources created in the last 7 days."""

    environments: list[Environment]
    """The environments the caller may read."""

    organization_has_environments: bool
    """Whether the organization has any environment at all, readable or not."""

    recent: list[RecentItem]
    """Created in the last 7 days, newest first, at most 10."""
