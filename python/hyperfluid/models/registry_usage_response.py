# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .registry_project_usage_response import RegistryProjectUsageResponse


@dataclasses.dataclass(kw_only=True)
class RegistryUsageResponse(BaseModel):
    """The per-harbor registry usage / quota read model (ADR-0014 #2303).

    Returns the **exact per-harbor quota limit** (from the Registry CR
    `spec.storage_quota_gb`; `null` ⇒ inherits the org `OrgStorage` quota), plus
    repository / tag **counts** and a **best-effort** size sum derived from the
    manifests the caller can pull. **Byte-level per-project usage accounting is
    DEFERRED to #2300** (push-time blob accounting in the broker); until then
    `byte_usage_pending = true` flags every size field as approximate and not
    authoritative — the UI (#2307) must label it as such."""

    approximate_size_bytes: int
    """Best-effort total size in bytes (`Σ config + layers` over visible tags).
    **Approximate** — see `byte_usage_pending`."""

    byte_usage_pending: bool
    """`true` in v1: byte-level usage is best-effort (summed from manifests the
    caller can see, blobs double-counted across projects à la Harbor) and
    **authoritative per-project byte accounting is pending #2300**. The UI
    must surface size as approximate while this is `true`."""

    projects: list[RegistryProjectUsageResponse]
    """Per-project rollup."""

    repository_count: int
    """Total repositories the caller can see (all projects, gated by org role)."""

    tag_count: int
    """Total tags across those repositories."""

    quota_limit_gb: int | None = None
    """Per-org storage quota in GB (exact, via the Ceph tenant `max_size`).
    `null` means the registry inherits the org's `OrgStorage` quota (the
    effective limit is resolved by the operator and not on the CR spec)."""
