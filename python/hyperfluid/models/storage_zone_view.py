# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StorageZoneView(BaseModel):
    """A `cephZones` catalog entry joined with whether the org has enabled it."""

    enabled: bool
    """Whether an OrgStorage exists for this org in this zone."""

    name: str

    primary: bool
    """The primary zone every org has; always enabled and never removable."""

    ready: bool
    """Whether the zone's OrgStorage is Ready (only meaningful when enabled)."""

    s3_gateway_enabled: bool
    """Whether this zone runs an S3 gateway (`spec.s3Gateway.enabled`, else the
    cluster default). The console uses it to hide gateway affordances rather
    than offer one that can only 409."""

    zone_id: str

    description: str | None = None

    external_endpoint: str | None = None
    """External S3 endpoint of the zone's OrgStorage, once provisioned."""
