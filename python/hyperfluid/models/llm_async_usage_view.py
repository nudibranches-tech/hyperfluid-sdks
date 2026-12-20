# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LlmAsyncUsageView(BaseModel):
    """What an organization holds in the plane, against its limits."""

    active_jobs: int
    """Jobs in a non-terminal state."""

    queued_items: int
    """Items `pending` or `running`."""

    queued_items_limit: int

    retention_hours_default: int
    """The retention rule's built-in value in hours (the organization's own rule applies to
    jobs finishing after it changed)."""

    stored_bytes: int
    """Ciphertext and reserved bytes of its files and jobs not yet purged."""

    stored_bytes_limit: int
