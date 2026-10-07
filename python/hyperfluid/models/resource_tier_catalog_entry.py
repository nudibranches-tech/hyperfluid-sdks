# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_tier import ResourceTier


@dataclasses.dataclass(kw_only=True)
class ResourceTierCatalogEntry(BaseModel):
    """One row of the tier catalog: everything `ResourceTier::to_resource_requirements`
    would put on a new container app's CRD spec, plus the derived bonus,
    spelled out for direct display rather than requiring the frontend to
    parse `"312m"`-style quantity strings."""

    bonus_cpu_millis: int
    """The free burst given away above the sold envelope
    (`cpu_limit_millis - entitlement_cpu_millis`)."""

    cpu_limit_millis: int
    """The burst ceiling: `CaasTierConfig::limit_ratio` of
    `entitlement_cpu_millis`, floored at `CaasTierConfig::limit_floor_millis`."""

    cpu_request_millis: int
    """What the scheduler actually reserves: `CaasTierConfig::reserved_ratio`
    of `entitlement_cpu_millis`."""

    entitlement_cpu_millis: int
    """What the customer buys and is billed for (ADR-0012 `× replicas`)."""

    memory: str
    """Memory request and limit (equal — RAM does not get a burst ceiling)."""

    tier: ResourceTier
