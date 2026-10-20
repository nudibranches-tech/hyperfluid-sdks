# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fixable_counts import FixableCounts
    from .image_ref import ImageRef
    from .scan_state import ScanState
    from .vulnerability_counts import VulnerabilityCounts
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class WorkloadRow(BaseModel):
    """One workload row — containers of a `(namespace, kind, name)` group rolled
    up to the images they run and the worst-case posture across them."""

    containers: int

    counts: VulnerabilityCounts

    egress_policy: bool

    exposed: bool

    exposure_hosts: list[str]

    fixable: FixableCounts

    images: list[ImageRef]

    ingress_policy: bool

    internal: bool
    """Every container of this workload is platform machinery (the per-org
    OPA, the DataDock's Trino, Strimzi's entity operator…). Only ever
    `true` in a cockpit ([`Audience::Platform`]) response — an
    organization never sees such a workload at all."""

    kind: WorkloadKind

    name: str

    namespace: str

    restart_count: int

    risk_tier: int

    scan_state: ScanState

    harbor_id: UUID | None = None

    harbor_slug: str | None = None

    last_termination_reason: str | None = None

    organization_id: UUID | None = None

    severity_max: str | None = None
