# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .coverage import Coverage
    from .rule_gate import RuleGate
    from .rules_evaluation import RulesEvaluation


@dataclasses.dataclass(kw_only=True)
class Readiness(BaseModel):
    """Whether a Change can be put in use now, and why not."""

    blockers: list[str]
    """What stops it: `not_in_review`, `approvals_pending`, `build_missing`, a failing invariant..."""

    can_put_in_use: bool
    """Apply (or Ship) would be accepted now."""

    checks: Coverage

    evaluation: RulesEvaluation

    gate: RuleGate

    needs: list[str]
    """The approvals still missing, as the requester reads them ("Needs the administrators: Apps
    reachable from outside the organization are checked by the administrators.")."""
