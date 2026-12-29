# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tagged_kind import TaggedKind


@dataclasses.dataclass(kw_only=True)
class TaggedResource(BaseModel):
    """A resource carrying one of the asked tags."""

    id: str

    kind: TaggedKind

    name: str

    scheduled: bool
    """A saved query with a schedule, which opens on its scheduled-query
    page; `false` for every other resource."""

    tags: list[str]
    """Every tag of the resource, in its stored order."""

    harbor_id: UUID | None = None
    """`null` for a kind that belongs to no environment (secrets)."""

    harbor_slug: str | None = None
    """The environment's slug, to build the resource's link without a second request."""

    parent_id: str | None = None
    """The parent resource: the managed PostgreSQL of a user, the VM of a VM
    user, the data dock of a saved query."""

    slug: str | None = None
