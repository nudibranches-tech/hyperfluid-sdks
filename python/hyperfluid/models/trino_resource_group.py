# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TrinoResourceGroup(BaseModel):
    """One resource group.

    `hard_concurrency_limit` and `max_queued` are required by Trino itself, so
    they are required here rather than defaulted — a default would be a number
    the platform invented and then froze into the user's configuration."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "hard_concurrency_limit": "hardConcurrencyLimit",
        "max_queued": "maxQueued",
        "scheduling_policy": "schedulingPolicy",
        "soft_memory_limit": "softMemoryLimit",
    }

    hard_concurrency_limit: int
    """Queries this group may run at once."""

    max_queued: int
    """Queries that may wait. Beyond it, Trino rejects with
    `QUERY_QUEUE_FULL` rather than queueing further."""

    name: str
    """Dotted path, e.g. `global` or `global.batch`."""

    scheduling_policy: str | None = None
    """`fair`, `weighted`, `weighted_fair` or `query_priority`. Absent means
    Trino's own default."""

    soft_memory_limit: str | None = None
    """Share of cluster memory, as a percentage (`"50%"`) or an absolute size
    (`"10GB"`). Absent means Trino's own default."""


class _TrinoResourceGroupParamRequired(t.TypedDict):
    hardConcurrencyLimit: int
    """Queries this group may run at once."""

    maxQueued: int
    """Queries that may wait. Beyond it, Trino rejects with
    `QUERY_QUEUE_FULL` rather than queueing further."""

    name: str
    """Dotted path, e.g. `global` or `global.batch`."""


class TrinoResourceGroupParam(_TrinoResourceGroupParamRequired, total=False):
    """The JSON of :class:`TrinoResourceGroup` as a dict, keyed by its JSON names: methods take either."""

    schedulingPolicy: str | None
    """`fair`, `weighted`, `weighted_fair` or `query_priority`. Absent means
    Trino's own default."""

    softMemoryLimit: str | None
    """Share of cluster memory, as a percentage (`"50%"`) or an absolute size
    (`"10GB"`). Absent means Trino's own default."""
