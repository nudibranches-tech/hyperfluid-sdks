# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_mode import EgressMode
    from .workload_item_status import WorkloadItemStatus


@dataclasses.dataclass(kw_only=True)
class WorkloadEgressStatus(BaseModel):
    """The `WorkloadEgressStatus` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "missing_lists": "missingLists",
        "observed_generation": "observedGeneration",
    }

    compliant: bool
    """Every attached list exists and every item of it is Accepted and held by the environment."""

    enforced: bool
    """The workload's egress policy is in force in the `Enforced` mode."""

    mode: EgressMode

    items: list[WorkloadItemStatus] | None = None
    """Items of the attached lists and of what the environment applies. At most 200 are listed."""

    missing_lists: list[str] | None = None

    observed_generation: int | None = None
