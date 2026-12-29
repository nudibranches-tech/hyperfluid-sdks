# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_tier import ResourceTier


@dataclasses.dataclass(kw_only=True)
class ResourceTierCatalogEntry(BaseModel):
    """One row of the tier catalog: the resources a new container app gets with this tier, and its
    bonus."""

    bonus_cpu_millis: int
    """The free burst given away above the sold envelope
    (`cpu_limit_millis - entitlement_cpu_millis`)."""

    cpu_limit_millis: int
    """The burst ceiling, in millicores: derived from `entitlement_cpu_millis` by the platform's
    settings, with a minimum."""

    cpu_request_millis: int
    """What the scheduler reserves, in millicores: the share of `entitlement_cpu_millis` set by the
    platform."""

    entitlement_cpu_millis: int
    """What the customer buys and is billed for."""

    memory: str
    """Memory request and limit (equal — RAM does not get a burst ceiling)."""

    tier: ResourceTier
