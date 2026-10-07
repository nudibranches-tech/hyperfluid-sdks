# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OptimizeRunMetrics(BaseModel):
    """Run-level totals across every table the run touched."""

    budget_exhausted: bool
    """True when the run stopped starting tables because it hit its budget."""

    bytes_after: int

    bytes_before: int

    files_after: int

    files_before: int

    snapshots_after: int

    snapshots_before: int

    tables_skipped: int
    """Tables skipped because nothing changed since the last successful run."""

    tables_conflicted: int | None = None
    """Tables the run had to leave alone because a concurrent writer kept
    winning the commit. Not failures — the next run tries them again.

    `#[serde(default)]` because a runner image that predates the field still
    reports, and a missing count has to read as "none", not as a rejected
    report that leaves the run stuck on `running`."""
