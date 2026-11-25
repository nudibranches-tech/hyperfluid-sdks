# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scan_summary import ScanSummary


@dataclasses.dataclass(kw_only=True)
class RegistryProxyImageResponse(BaseModel):
    """One manifest a proxy cached, with where it came from."""

    digest: str

    first_synced_at: datetime

    last_synced_at: datetime

    pull_reference: str
    """The reference that pulls it through the platform registry."""

    repository: str
    """Repository path on the upstream (`library/nginx`)."""

    source: str
    """`pull` (a client pulled it) or `mirror` (the warm-up fetched it)."""

    upstream_reference: str
    """Where it comes from: `docker.io/library/nginx:1.27`."""

    scan: ScanSummary | None = None

    tag: str | None = None
    """Last tag it was reached by; absent when only ever pulled by digest."""
