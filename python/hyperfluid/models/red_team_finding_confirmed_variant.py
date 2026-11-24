# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .confidence_assessment import ConfidenceAssessment
    from .evidence_item import EvidenceItem
    from .execution import Execution
    from .red_team_condition import RedTeamCondition
    from .remediation import Remediation
    from .severity_assessment import SeverityAssessment
    from .trace_step import TraceStep


@dataclasses.dataclass(kw_only=True)
class RedTeamFindingConfirmedVariant(BaseModel):
    """The `RedTeamFindingConfirmedVariant` object."""

    conditions: list[RedTeamCondition]

    confidence: ConfidenceAssessment

    description: str

    evidence: list[EvidenceItem]

    execution: Execution

    fingerprint: str

    intended_behavior: str

    remediation: Remediation

    root_cause: str

    severity: SeverityAssessment

    title: str

    trace: list[TraceStep]

    verdict: t.Literal["confirmed"] = "confirmed"
