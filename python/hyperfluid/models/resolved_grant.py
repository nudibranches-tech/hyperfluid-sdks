# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResolvedGrant(BaseModel):
    """One fully-resolved effective permission for a principal: a permission the
    principal can exercise — directly, expanded from a role bundle, or inherited
    through a group — together with the scope it applies at and its effect. This
    is the exact projection the OPA enforcement reads, filtered to one subject,
    so the "resolved access" preview can never drift from what is enforced."""

    conditional: bool
    """`true` when the grant carries a principal-attribute condition, so the
    effective access is conditional rather than unconditional."""

    effect: str
    """`"allow"` | `"deny"`."""

    permission_key: str
    """`resource:action` permission key."""

    resource_id: str | None = None
    """Scope key within the family (a harbor slug, a folder path, or a `*`
    wildcard); `None` with `resource_type` = organization-wide."""

    resource_type: str | None = None
    """Resource family the scope targets; `None` = organization-wide."""
