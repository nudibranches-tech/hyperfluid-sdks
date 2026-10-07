# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegistryProjectUsageResponse(BaseModel):
    """Per-project usage rollup within the registry (counts + best-effort size)."""

    approximate_size_bytes: int
    """Best-effort sum of manifest sizes (`config + layers`) across this
    project's tags, in bytes. **Approximate** — see
    [`byte_usage_pending`](RegistryUsageResponse::byte_usage_pending)."""

    project: str
    """The `<project-name>` segment."""

    repository_count: int
    """Number of repositories under this project (the caller can pull from)."""

    tag_count: int
    """Total number of tags across this project's repositories."""
