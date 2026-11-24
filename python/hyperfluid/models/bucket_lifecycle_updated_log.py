# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .lifecycle_rule_audit import LifecycleRuleAudit


@dataclasses.dataclass(kw_only=True)
class BucketLifecycleUpdatedLog(BaseModel):
    """Audit payload of a lifecycle change: the rules before and after."""

    actor: str
    """`user:<user id>` or `sa:<client id>`."""

    origin: str
    """`console` (REST) or `s3` (delegated)."""

    resource_id: str
    """`<environment slug>/<object name>`."""

    current: list[LifecycleRuleAudit] | None = None

    previous: list[LifecycleRuleAudit] | None = None
