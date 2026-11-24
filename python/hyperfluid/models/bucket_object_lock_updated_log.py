# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .retention_audit import RetentionAudit


@dataclasses.dataclass(kw_only=True)
class BucketObjectLockUpdatedLog(BaseModel):
    """Audit payload of a default retention change on a locked bucket."""

    actor: str
    """`user:<user id>` or `sa:<client id>`."""

    origin: str
    """`console` (REST) or `s3` (delegated)."""

    resource_id: str
    """`<environment slug>/<object name>`."""

    current: RetentionAudit | None = None

    previous: RetentionAudit | None = None
