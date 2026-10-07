# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DevWorkstationMetrics(BaseModel):
    """Live resource usage for a workstation pod. Every field is independently
    nullable: a `null` means "couldn't be measured right now" (metrics-server
    unavailable, exec failed, no limit set), not zero."""

    cpu_limit_millicores: int | None = None
    """Sum of container CPU limits, in millicores. `null` when no limit is set."""

    cpu_millicores: int | None = None
    """CPU currently used, in millicores. From the metrics API when available,
    otherwise sampled from the container cgroup. `null` only when both fail."""

    disk_total_bytes: int | None = None
    """Total bytes of the `/workspace` volume. `null` when the `df` exec failed."""

    disk_used_bytes: int | None = None
    """Bytes used on the `/workspace` volume. `null` when the `df` exec failed."""

    memory_bytes: int | None = None
    """Memory currently used, in bytes. From the metrics API when available,
    otherwise read from the container cgroup. `null` only when both fail."""

    memory_limit_bytes: int | None = None
    """Sum of container memory limits, in bytes. `null` when no limit is set."""
