# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ObjectStorageReplicatedLog(BaseModel):
    """Audit payload for one bucket of one replication run: who read (the
    Replication Manager's principal), which bucket, what reached the backup
    target and when; never an object key, its content or a credential."""

    bucket: str
    """`<namespace>/<HFBucket name>`, or the audit lakehouse bucket's name."""

    bytes_copied: int

    complete: bool
    """Every step ran without a failure before the run's deadline."""

    delete_markers: int

    denied: bool
    """A failure was a 403: something denies the principal this bucket."""

    failures: int

    finished_at: datetime

    objects_copied: int

    principal: str
    """Always [`OBJECT_REPLICATION_PRINCIPAL`]."""

    run: str
    """The run's Job name."""

    started_at: datetime

    consistent_as_of: datetime | None = None
    """The copy holds every object written before this, when `complete`."""

    zone: str | None = None
