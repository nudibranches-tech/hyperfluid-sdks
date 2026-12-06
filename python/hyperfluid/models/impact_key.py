# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .risk_tag import RiskTag


@dataclasses.dataclass(kw_only=True)
class ImpactKey(BaseModel):
    """One permission the request would confer."""

    description: str
    """What the permission lets its holder do; empty for a key the catalog of
    this release does not know."""

    held_by_target: bool
    """The requester already holds the key on the scope for as long as asked."""

    key: str

    outlives_access: bool
    """The key mints a credential that keeps working after the access that
    created it ends (so an approver must hold it permanently)."""

    risk_tags: list[RiskTag]
    """Why the key is risky. No tag on a key the release does not know reads as
    "unknown impact" and counts as sensitive."""
