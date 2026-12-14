# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .coverage import Coverage
    from .pinned_release import PinnedRelease
    from .team import Team


@dataclasses.dataclass(kw_only=True)
class ProductSummary(BaseModel):
    """The `ProductSummary` object."""

    coverage: Coverage

    id: UUID

    name: str

    needs_owner: bool

    open_work: int
    """The Changes still in progress: drafts, Changes in review, and applied Changes whose code
    Production does not run yet."""

    slug: str

    owner: Team | None = None

    parent_id: UUID | None = None
    """The group the product sits in; absent at the root."""

    production: PinnedRelease | None = None

    production_release: int | None = None

    staging: PinnedRelease | None = None

    staging_release: int | None = None
