# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeSessionResources(BaseModel):
    """The sandbox's live usage against the limits of its size. A field is
    `null` when it could not be measured (no metrics-server, a failed exec, no
    limit set); a CPU of 0 is an idle sandbox."""

    measured_at: datetime
    """When the sandbox was measured; readings are shared for a few seconds."""

    cpu_limit_millicores: int | None = None

    cpu_millicores: int | None = None
    """CPU used, summed over the pod's containers."""

    disk_total_bytes: int | None = None

    disk_used_bytes: int | None = None
    """Used and total size of the workspace volume."""

    memory_bytes: int | None = None
    """Memory used, summed over the pod's containers."""

    memory_limit_bytes: int | None = None
