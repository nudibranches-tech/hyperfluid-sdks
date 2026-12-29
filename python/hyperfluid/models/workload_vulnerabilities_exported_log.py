# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkloadVulnerabilitiesExportedLog(BaseModel):
    """Audit payload for an export of the vulnerabilities of an organization's workloads."""

    format: str
    """`json`, `csv` or `markdown`."""

    vulnerabilities: int
    """How many vulnerabilities it carried."""

    workloads: int
    """How many workloads the export covered."""

    harbor_id: UUID | None = None
    """The exported environment; absent when the export covers all of them."""
