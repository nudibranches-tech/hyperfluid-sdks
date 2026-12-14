# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Approvable(BaseModel):
    """An approval the catalog's rules ask of the Change that the caller may give right now."""

    reason: str
    """Why the rule asks ("Apps reachable from outside are checked by IT")."""

    rule_id: UUID

    rule_version: int

    subject_hash: str
    """What the approval binds to: send it back with the approval."""
