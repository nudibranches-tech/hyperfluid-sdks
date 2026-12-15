# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .coverage import Coverage
    from .item_counts import ItemCounts
    from .resource_change import ResourceChange
    from .screen_change import ScreenChange


@dataclasses.dataclass(kw_only=True)
class VersionChanges(BaseModel):
    """What a version changes since the version in use, as an approver reads it. A `*_before` field is
    absent on a first version (nothing in use) and present otherwise, equal or not."""

    checks: Coverage

    exposed: list[str]
    """The parts exposed on their public route, so reachable from outside the organization."""

    items: ItemCounts

    monthly_credits: int
    """The monthly ceiling of the app's model keys in Production, in credits."""

    resources: list[ResourceChange]
    """The resources added, removed, or whose model changed."""

    screens: list[ScreenChange]

    exposed_before: list[str] | None = None

    in_use_release_id: UUID | None = None
    """The release Production runs; absent for a first version."""

    monthly_credits_before: int | None = None
