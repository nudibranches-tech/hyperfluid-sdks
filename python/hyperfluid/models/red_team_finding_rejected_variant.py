# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .evidence_item import EvidenceItem
    from .trace_step import TraceStep


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingRejectedVariant(BaseModel):
    """The `RedTeamFindingRejectedVariant` object."""

    claimed_root_cause: str

    description: str

    evidence: list[EvidenceItem]

    fingerprint: str

    reason: str

    title: str

    trace: list[TraceStep]

    verdict: t.Literal["rejected"] = "rejected"
