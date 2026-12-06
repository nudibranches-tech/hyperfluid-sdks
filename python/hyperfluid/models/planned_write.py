# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .planned_effect import PlannedEffect
    from .principal_ref import PrincipalRef


@dataclasses.dataclass(kw_only=True)
class PlannedWrite(BaseModel):
    """One write approving would make."""

    effect: PlannedEffect

    principal: PrincipalRef

    current_ends_at: datetime | None = None
    """The end of what the slot holds today."""

    ends_at: datetime | None = None
    """When the access would end if approved now; `None` has no end."""

    scope_path: str | None = None
    """`None` is organization-wide."""
