# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision_status import DecisionStatus


@dataclasses.dataclass(kw_only=True)
class Decision(BaseModel):
    """An architecture decision with its reasons, in prose."""

    id: str

    status: DecisionStatus

    text: str

    title: str
