# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .backend_driver import BackendDriver
    from .zone_bucket_options import ZoneBucketOptions


@dataclasses.dataclass(kw_only=True)
class StorageZoneView(BaseModel):
    """A `cephZones` catalog entry joined with whether the org has enabled it."""

    driver: BackendDriver

    enabled: bool
    """Whether an OrgStorage exists for this org in this zone."""

    grant_primary: bool
    """The organization's `ObjectStorageGrant` on this zone marks it
    `spec.primary` (ADR-0048, plan item 3.4a): the bucket-creation picker
    defaults to it. Distinct from [`StorageZoneView::primary`], which
    marks the platform's `default` zone, not an organization's choice."""

    granted: bool
    """Always `true`: this listing already excludes every zone the
    organization's grant does not cover (ADR-0048 D4). Kept explicit so a
    client never has to infer "granted" from list membership alone."""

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

    bucket_options: ZoneBucketOptions | None = None

    description: str | None = None

    endpoint: str | None = None
    """The backend's own declared endpoint, present only for an `s3`-driver
    backend (its `spec.s3.endpoint`) — known even before the organization
    enables it. A `cephRgw` backend has no endpoint of its own; once
    enabled its per-organization endpoint is `external_endpoint`."""

    external_endpoint: str | None = None
    """External S3 endpoint of the zone's OrgStorage, once provisioned. s0's
    own external endpoint (ADR-0048 Amendment 1 / decommission PR 7,
    decision 7, 2026-09-30: RGW no longer has one at all)."""

    s3_name_prefix: str | None = None
    """The fixed prefix every bucket's S3 name gets on this zone, present only
    when its driver is `s3` (ADR-0048 D6): the console always prepends it,
    so the create form shows it as a non-editable part of the name instead
    of letting the tenant type a name the backend would refuse."""

    tier: str | None = None
    """The backend's free-form tier label (`standard`, `archive`, `nvme-hot`,
    ...), presentation only (ADR-0048 decision 43). Absent when the backend
    declares none: no default is resolved, and no tier is shown."""
