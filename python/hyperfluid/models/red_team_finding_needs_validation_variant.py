# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .evidence_item import EvidenceItem
    from .trace_step import TraceStep
    from .validation_plan import ValidationPlan


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingNeedsValidationVariant(BaseModel):
    """The `RedTeamFindingNeedsValidationVariant` object."""

    blockers: list[str]

    claimed_root_cause: str

    description: str

    evidence: list[EvidenceItem]

    fingerprint: str

    title: str

    trace: list[TraceStep]

    validation_plan: ValidationPlan

    verdict: t.Literal["needs_validation"] = "needs_validation"
