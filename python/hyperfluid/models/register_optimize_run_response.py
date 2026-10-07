# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegisterOptimizeRunResponse(BaseModel):
    """What the runner needs back to do its job: which run it owns, and the
    snapshot each table was last left optimized at (the `skip_unchanged`
    comparison basis)."""

    previous_snapshots: dict[str, str]
    """Fully qualified table name (`catalog.schema.table`, exactly as the run
    reports it in `table_results`) → the snapshot id the most recent run
    that finished that table left it at. Empty when `skip_unchanged` is off,
    or when no run has finished a table yet."""

    run_id: UUID
