# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomResourceInput(BaseModel):
    """Explicit CPU + memory for a "custom" flavor (#4275) — the alternative to
    `resource_tier` for a customer whose workload sits between two catalog
    tiers. Mutually exclusive with `resource_tier` on the request body: a
    request setting both is rejected by [`resolve_resource_requirements`]."""

    cpu_millis: int
    """Sold/billed CPU entitlement, in millicores. Bounded by
    [`CUSTOM_CPU_MILLIS_MIN`]..=[`CUSTOM_CPU_MILLIS_MAX`] — the same span
    the tier catalog itself covers. Request and limit are derived from
    this value exactly like a tier's sold number (see
    [`custom_resource_requirements`])."""

    memory_mib: int
    """Memory, in MiB. Bounded by
    [`CUSTOM_MEMORY_MIB_MIN`]..=[`CUSTOM_MEMORY_MIB_MAX`]. Request and
    limit are both set to this value — memory never gets a burst ceiling,
    the same rule every tier follows."""


class CustomResourceInputParam(t.TypedDict):
    """The JSON of :class:`CustomResourceInput` as a dict, keyed by its JSON names: methods take either."""

    cpu_millis: int
    """Sold/billed CPU entitlement, in millicores. Bounded by
    [`CUSTOM_CPU_MILLIS_MIN`]..=[`CUSTOM_CPU_MILLIS_MAX`] — the same span
    the tier catalog itself covers. Request and limit are derived from
    this value exactly like a tier's sold number (see
    [`custom_resource_requirements`])."""

    memory_mib: int
    """Memory, in MiB. Bounded by
    [`CUSTOM_MEMORY_MIB_MIN`]..=[`CUSTOM_MEMORY_MIB_MAX`]. Request and
    limit are both set to this value — memory never gets a burst ceiling,
    the same rule every tier follows."""
