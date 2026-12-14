# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .gate_item import GateItem


@dataclasses.dataclass(kw_only=True)
class RuleGate(BaseModel):
    """The gate of a version: each needed approval, met or not, on the subject they bind to."""

    items: list[GateItem]

    subject_hash: str
    """What an approval binds to now: send it back with an approval."""
