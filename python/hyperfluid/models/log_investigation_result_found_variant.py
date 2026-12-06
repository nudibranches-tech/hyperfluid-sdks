# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .evidence import Evidence
    from .investigation_confidence import InvestigationConfidence
    from .suggested_fix import SuggestedFix


@dataclasses.dataclass(kw_only=True)
class LogInvestigationResultFoundVariant(BaseModel):
    """The `LogInvestigationResultFoundVariant` object."""

    cause: str
    """At most 1200 characters, plain text."""

    confidence: InvestigationConfidence

    evidence: list[Evidence]
    """1 to 8 entries."""

    fixes: list[SuggestedFix]
    """0 to 4 entries."""

    outcome: t.Literal["found"] = "found"
