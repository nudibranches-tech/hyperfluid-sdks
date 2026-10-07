# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .table_health_finding_kind import TableHealthFindingKind
    from .table_health_severity import TableHealthSeverity


@dataclasses.dataclass(kw_only=True)
class TableHealthFinding(BaseModel):
    """One reason a table is not healthy."""

    kind: TableHealthFindingKind

    observed: float
    """The measured value. Its unit depends on `kind`; see the variant docs."""

    remedy: str
    """The maintenance operation that fixes it — `compact_files`,
    `expire_snapshots`."""

    severity: TableHealthSeverity

    threshold: float
    """The value `observed` had to cross for this finding to fire, on the same
    scale. Returned so the UI can say what the verdict was measured against
    instead of asking the reader to trust it."""
