# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matched_finding import MatchedFinding


@dataclasses.dataclass(kw_only=True)
class RuleMatch(BaseModel):
    """The `RuleMatch` object."""

    match_count: int

    sample: list[MatchedFinding]
    """The most severe matched findings, highest CVSS first."""

    cvss_max: float | None = None
