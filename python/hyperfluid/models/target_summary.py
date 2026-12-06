# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .target_line import TargetLine


@dataclasses.dataclass(kw_only=True)
class TargetSummary(BaseModel):
    """What the requester holds today and how they asked before."""

    approved_90d: int

    hidden_lines: int
    """Bindings in environments the viewer cannot read, counted and not named."""

    lines: list[TargetLine]
    """The requester's own bindings in the organization and in the environments
    the viewer can read."""

    rejected_90d: int

    requests_90d: int
    """Requests the requester opened in the last 90 days, this one excluded."""
