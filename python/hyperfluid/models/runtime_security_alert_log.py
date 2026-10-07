# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .runtime_alert_priority import RuntimeAlertPriority


@dataclasses.dataclass(kw_only=True)
class RuntimeSecurityAlertLog(BaseModel):
    """One Falco detection, after redaction, dedup and attribution — the shape
    actually persisted. Fields Falco's `output_fields` may omit (rule
    dependent — see falcosidekick's own docs) are `Option`; forcing them
    non-optional would make ingestion brittle to Falco's own rule authoring."""

    first_seen: datetime

    is_platform_namespace: bool
    """`true` when the namespace resolver (D3) placed this alert in a
    platform namespace rather than a tenant one — distinct from
    unattributed (no organization AND `is_platform_namespace == false`)."""

    last_seen: datetime

    node: str

    occurrences: int
    """Repeats collapsed by the ingestion dedup window (D4). `1` when unique."""

    output: str
    """Falco's rendered message, **after the D4 scrubber** — never verbatim."""

    priority: RuntimeAlertPriority

    rule: str

    source: str
    """`"syscall"` today; `"k8s_audit"` once that plugin lands (phase 2)."""

    tags: list[str]

    container_id: str | None = None

    container_image: str | None = None

    falco_uuid: str | None = None

    harbor_id: UUID | None = None

    namespace: str | None = None

    pod: str | None = None

    process: str | None = None

    process_cmdline: str | None = None
    """Scrubbed and length-capped before storage — see
    `runtime_security::redact`. Never verbatim."""
