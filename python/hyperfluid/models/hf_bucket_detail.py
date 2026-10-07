# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_origin import ResourceOrigin


@dataclasses.dataclass(kw_only=True)
class HfBucketDetail(BaseModel):
    """The `HFBucketDetail` object."""

    created_at: str

    freeze_writes: bool
    """True when writes are administratively frozen on this bucket."""

    harbor_name: str

    name: str

    quota_is_default: bool
    """True when `quota_gb` reflects the org-wide default rather than an
    explicit per-bucket override (the bucket has no `spec.quotaGb` and
    inherits `OrgStorage.defaultPerBucketQuotaGb`). Lets the UI show the
    inherited value without pinning it as an override on save."""

    ready: bool

    region: str
    """S3-protocol region clients must sign with. This is the RGW zonegroup
    `api_name` the backend signs SigV4 against (`"default"`), **not** a
    physical location — surfaced so SDKs can be configured correctly."""

    s3_gateway_enabled: bool
    """True when this bucket's zone runs an S3 gateway, i.e. when a session
    could actually be minted for it. Resolved with the SAME predicate the
    session endpoint enforces, so the console cannot offer a credential the
    server would refuse — nor hide one it would grant."""

    zone_id: str
    """Storage zone the bucket lives in (`"default"` for the primary)."""

    bucket_name: str | None = None
    """Tenant-prefixed bucket name materialized by the operator on RGW
    (i.e. `.status.bucket_name`). Equals `name` for non-prefixed
    deployments; surfaced separately so the UI can show what the
    underlying object store actually sees. `None` while the operator
    has not yet stamped the status field."""

    endpoint: str | None = None
    """External HTTPS S3 endpoint URL clients use to reach this bucket."""

    object_count: int | None = None
    """Object count. `None` if storage stats are temporarily unavailable."""

    quota_gb: int | None = None
    """Effective per-bucket quota in GB actually enforced on RGW: an explicit
    `spec.quotaGb` override if set, otherwise the org-wide default. `None`
    means no quota is enforced (genuinely unlimited)."""

    size_bytes: int | None = None
    """Cumulative size in bytes. `None` if storage stats are temporarily
    unavailable."""

    source: ResourceOrigin | None = None

    status_message: str | None = None
