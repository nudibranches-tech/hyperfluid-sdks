# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomResourceInput(BaseModel):
    """Explicit CPU + memory for a "custom" flavor — the alternative to `resource_tier` for a
    customer whose workload sits between two catalog tiers. Mutually exclusive with `resource_tier`:
    a request setting both is refused."""

    cpu_millis: int
    """Sold/billed CPU entitlement, in millicores. From 50 to 8000. The request and the limit are
    derived from it, as for a tier."""

    memory_mib: int
    """Memory, in MiB. From 64 to 8192. Request and limit are both set to this value — memory never
    gets a burst ceiling, the same rule every tier follows."""


class CustomResourceInputParam(t.TypedDict):
    """The JSON of :class:`CustomResourceInput` as a dict, keyed by its JSON names: methods take either."""

    cpu_millis: int
    """Sold/billed CPU entitlement, in millicores. From 50 to 8000. The request and the limit are
    derived from it, as for a tier."""

    memory_mib: int
    """Memory, in MiB. From 64 to 8192. Request and limit are both set to this value — memory never
    gets a burst ceiling, the same rule every tier follows."""
