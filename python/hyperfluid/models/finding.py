# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Finding(BaseModel):
    """One compacted finding — the shape both `compact_findings` callers (the
    console's `WorkloadVulnerability` DTO, and any future consumer) mirror.

    The scoring fields (ADR-0055 §1) are optional on the wire: rows written
    before they existed, and scanners that do not report them, read back as
    `None`/empty rather than failing to deserialize."""

    id: str
    """`VulnerabilityID`, e.g. `CVE-2024-12345`."""

    installed_version: str

    pkg_name: str

    severity: str
    """Canonical UPPERCASE severity token."""

    target: str
    """The scanned `Target` (e.g. the layer or lockfile) this finding came
    from — the enclosing `Results[]` entry's `Target`, not per-finding."""

    cvss_score: float | None = None
    """Highest relevant CVSS base score (v4 or v3), see
    [`crate::workload_security::scan_report`] for the source order."""

    cvss_vector: str | None = None
    """The vector that score came from, e.g. `CVSS:3.1/AV:N/AC:L/PR:N/…`."""

    cwe_ids: list[str] | None = None
    """`CWE-<n>` identifiers, as the scanner reports them."""

    description: str | None = None
    """Longer free text, kept short: the RCE classifier reads it when there is
    no CWE (Grype)."""

    epss: float | None = None
    """FIRST EPSS probability, when the scanner reports one (Grype)."""

    fixed_version: str | None = None

    kev: bool | None = None
    """Known exploited, when the scanner itself says so (Grype). The console
    also joins its own CISA KEV copy at evaluation time."""

    primary_url: str | None = None

    published_at: datetime | None = None

    title: str | None = None
