# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaNodePoolMigrationResponse(BaseModel):
    """The migration of a cluster's brokers off the legacy `brokers` node pool."""

    phase: str
    """Step of the migration: `requested`, `pending` (the new pool is being created),
    `newPoolReady`, `rebalancing` (the partitions move), `demotingOldPool` (the legacy pool
    becomes a controller pool), `done`, or `failed` (see `message`)."""

    from_pool: str | None = None
    """The legacy pool the brokers leave."""

    message: str | None = None
    """Why the migration failed or was refused, or what the current step waits for."""

    to_pool: str | None = None
    """The pool the brokers move to."""
