# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assignee import Assignee


@dataclasses.dataclass(kw_only=True)
class Blocker(BaseModel):
    """What stops the next step before anyone presses it, with whom to ask."""

    code: str
    """`feature_missing`, `workstation_permission_missing`, `runner_permission_missing`, `model_not_configured`,
    `branch_unprotected`, `item_conflict`…"""

    text: str
    """The plain sentence the Change shows."""

    ask: list[Assignee] | None = None
