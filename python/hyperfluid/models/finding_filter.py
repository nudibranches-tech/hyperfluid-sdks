# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .risk_class import RiskClass, RiskClassLiteral
    from .severity import Severity, SeverityLiteral


@dataclasses.dataclass(kw_only=True)
class FindingFilter(BaseModel):
    """Which findings count. A finding counts when it passes every filter set."""

    classes_any: list[RiskClass] | None = None
    """The finding has at least one of these classes."""

    fixable_only: bool | None = None
    """Only findings a fixed version exists for."""

    kev_only: bool | None = None
    """Only known-exploited (CISA KEV) findings."""

    min_cvss: float | None = None
    """CVSS base score at least this (0–10)."""

    min_epss: float | None = None
    """EPSS probability at least this (0–1)."""

    min_severity: Severity | None = None

    older_than_days: int | None = None
    """Only findings published more than this many days ago (the fix SLA)."""


class FindingFilterParam(t.TypedDict, total=False):
    """The JSON of :class:`FindingFilter` as a dict, keyed by its JSON names: methods take either."""

    classes_any: t.Sequence[RiskClass | RiskClassLiteral]
    """The finding has at least one of these classes."""

    fixable_only: bool
    """Only findings a fixed version exists for."""

    kev_only: bool
    """Only known-exploited (CISA KEV) findings."""

    min_cvss: float | None
    """CVSS base score at least this (0–10)."""

    min_epss: float | None
    """EPSS probability at least this (0–1)."""

    min_severity: Severity | SeverityLiteral | None

    older_than_days: int | None
    """Only findings published more than this many days ago (the fix SLA)."""
