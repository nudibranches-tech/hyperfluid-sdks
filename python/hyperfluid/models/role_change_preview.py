# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .role_holders import RoleHolders


@dataclasses.dataclass(kw_only=True)
class RoleChangePreview(BaseModel):
    """What an edit of a role's permission bundle would do (ADR-0077 cycle 2,
    D-C2-15)."""

    becomes_sensitive: bool
    """The role holds no sensitive permission today and would after the edit."""

    holders: RoleHolders

    lose_elsewhere_held: int
    """Holders that keep a removed permission through another allow."""

    needs_request: bool
    """Saving the added permissions directly is refused
    (`DIRECT_CHANGE_NEEDS_REQUEST`): send a `role_change` request instead."""

    open_requests_reclassified: int
    """Open requests for the role that would then need the sensitive rule."""
