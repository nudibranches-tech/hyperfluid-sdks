# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .risk_class import RiskClass
    from .severity import Severity


@dataclasses.dataclass(kw_only=True)
class MatchedFinding(BaseModel):
    """The `MatchedFinding` object."""

    classes: list[RiskClass]

    id: str

    severity: Severity

    cvss: float | None = None
