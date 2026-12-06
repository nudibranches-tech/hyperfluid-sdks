# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .self_limit import SelfLimit


@dataclasses.dataclass(kw_only=True)
class SelfLimits(BaseModel):
    """`GET|PUT .../sapience/budgets/limits` answer: every row the organization
    set, narrowest scope first."""

    limits: list[SelfLimit]
