# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .registry_project_usage_response import RegistryProjectUsageResponse


@dataclasses.dataclass(kw_only=True)
class RegistryUsageResponse(BaseModel):
    """The per-harbor registry usage / quota read model."""

    approximate_size_bytes: int
    """Best-effort total size in bytes (`Σ config + layers` over visible tags).
    **Approximate** — see `byte_usage_pending`."""

    byte_usage_pending: bool
    """`true` while byte-level usage is approximate: it is summed from the manifests the caller can
    see, and a layer shared by two projects counts twice. Show the size as approximate while
    this is `true`."""

    projects: list[RegistryProjectUsageResponse]
    """Per-project rollup."""

    repository_count: int
    """Total repositories the caller can see (all projects of the environment)."""

    tag_count: int
    """Total tags across those repositories."""

    effective_quota_bytes: int | None = None
    """The quota enforced on the registry's storage, in bytes, whether set on
    the registry or inherited. `null` when none is enforced, or when it
    could not be read."""

    quota_limit_gb: int | None = None
    """The quota set on this registry, in GB. `null` means it inherits one:
    `effective_quota_bytes` says which quota applies either way."""

    quota_reached: bool | None = None
    """The quota is reached: pushes are refused until storage is freed or the
    quota is raised."""

    storage_used_bytes: int | None = None
    """What the registry's storage holds, in bytes, everything included (images
    deleted but not yet garbage-collected too). This is what the quota is
    checked against, measured every 15 minutes. `null` when there is no
    recent measure."""
