# this file is @generated
import typing as t

from ..serialization import StrEnum


class WorkloadScanTrigger(StrEnum):
    """Wire form is snake_case (`first_sight`), matching every other API enum in
    this module (`Attribution`, `ScanState`, `FlowDirection`, `FlowVerdict`,
    `RescanScope`) — camelCase stays confined to the CRD's OWN
    `WorkloadScanTrigger` (`hf_lib_domain_core::workload_security::scan_crd`),
    a genuinely different type this crate never derives `Serialize` for on
    the API surface (see `crd_trigger()` in `workload_scan_sweeper_job.rs`,
    the one place the two meet)."""

    FIRST_SIGHT = "first_sight"
    SCHEDULED = "scheduled"
    MANUAL = "manual"
    DB_UPDATE = "db_update"


WorkloadScanTriggerLiteral: t.TypeAlias = t.Literal[
    "first_sight", "scheduled", "manual", "db_update"
]
"""The values of :class:`WorkloadScanTrigger`, which arguments take as plain strings too."""
