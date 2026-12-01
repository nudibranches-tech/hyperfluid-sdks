# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .placement_product import PlacementProduct


@dataclasses.dataclass(kw_only=True)
class PlacementDefaultItem(BaseModel):
    """One default of the organization."""

    editable: bool
    """False when the platform's configuration declares it: only the
    platform administrator changes it."""

    effective: bool
    """False when the organization may no longer use the group (revoked,
    deleted): the resolver skips it and the next level applies."""

    group: str
    """The group (`shared-pool` for the shared pool)."""

    product: PlacementProduct

    shared_pool: bool

    display_name: str | None = None
    """The group's display name; null for the shared pool or a group that no
    longer exists."""

    harbor: UUID | None = None
    """Harbor id; absent for the organization-level default."""
