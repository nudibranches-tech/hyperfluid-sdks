# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScanTrigger(StrEnum):
    """What requested a scan (DB `registry_scan_trigger` ENUM). Mirrors the
    `ScanTrigger` carried on the `RegistryScan` CRD (`hf_lib_domain_core`); kept
    as a separate console-DB enum so the domain crate takes no console dep."""

    PUSH = "push"
    SCHEDULED = "scheduled"
    MANUAL = "manual"


ScanTriggerLiteral: t.TypeAlias = t.Literal["push", "scheduled", "manual"]
"""The values of :class:`ScanTrigger`, which arguments take as plain strings too."""
