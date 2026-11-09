# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VerdictEvidenceLoopingAgentVariant(BaseModel):
    """The `VerdictEvidenceLoopingAgentVariant` object."""

    count: int
    """How many times it ran inside the window."""

    fingerprint: str
    """`sql_fingerprint_hash` of the repeated query."""

    rule: t.Literal["looping_agent"] = "looping_agent"

    threshold: int
    """The `loop_per_minute` threshold in force."""

    window_end: datetime

    window_start: datetime
