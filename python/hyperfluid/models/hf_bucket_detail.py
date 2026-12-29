# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_tags_view import BucketTagsView
    from .config_applied_view import ConfigAppliedView
    from .resource_origin import ResourceOrigin


@dataclasses.dataclass(kw_only=True)
class HfBucketDetail(BaseModel):
    """The `HFBucketDetail` object."""

    config_applied: ConfigAppliedView

    created_at: str

    freeze_writes: bool
    """True when writes are administratively frozen on this bucket."""

    harbor_name: str

    name: str

    quota_is_default: bool
    """True when `quota_gb` is inherited rather than an explicit per-bucket
    override: the bucket has no `spec.quotaGb` and gets
    `OrgStorage.defaultPerBucketQuotaGb`, or the grant's cap. Lets the UI
    show the inherited value without pinning it as an override on save."""

    ready: bool

    region: str
    """S3-protocol region clients must sign with. Sign the requests with it: it is **not** a
    physical location."""

    s3_gateway_enabled: bool
    """True when this bucket's zone runs an S3 gateway, i.e. when a session
    could actually be minted for it. Resolved with the SAME predicate the
    session endpoint enforces, so the console cannot offer a credential the
    server would refuse — nor hide one it would grant."""

    tags: BucketTagsView

    zone_id: str
    """Storage zone the bucket lives in (`"default"` for the primary)."""

    backup_lock_metadata_not_preserved: bool | None = None
    """The bucket is under Object Lock and the platform backs up its backend
    (`Managed` coverage), but that copy keeps neither the retention, the
    legal holds nor the previous versions: a restore would not be locked
    as the bucket is. False for a bucket the platform does not back up."""

    bucket_name: str | None = None
    """Name of the bucket on the S3 endpoint, which may carry an organization prefix. Absent until
    the bucket is created."""

    deleting: bool | None = None
    """True once the bucket is being deleted and is not gone yet: whatever `ready` says, the bucket
    is on its way out."""

    endpoint: str | None = None
    """External HTTPS S3 endpoint URL clients use to reach this bucket."""

    object_count: int | None = None
    """Object count from the same reading. Absent likewise."""

    quota_gb: int | None = None
    """Effective per-bucket quota in GB: an explicit `spec.quotaGb` override if
    set, otherwise the org-wide default, capped by the organization's grant
    on the zone. Absent means no quota is enforced (genuinely unlimited)."""

    read_only: bool | None = None
    """True when the bucket's grant on its backend is gone: the bucket is kept and readable,
    but writes are refused and nothing new is created on it."""

    read_only_reason: str | None = None
    """Why the bucket is read-only, in the platform's words. For a message shown to users, use
    `read_only_reason_code` instead."""

    read_only_reason_code: str | None = None
    """The `GrantRevoked` condition's reason, a stable code for why the
    bucket is read-only: `NoGrant`, `HarborNotGranted`, `DuplicateGrant`,
    `BackendNotFound`, `PlatformBackend`, `SharedIsolationNotAccepted`
    (the platform's `GrantRefusal` reasons), or `GrantRevoked` when it
    gave none."""

    ready_reason: str | None = None
    """The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
    `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
    bucket from one still provisioning."""

    size_bytes: int | None = None
    """Bytes the bucket holds on its backend, unfinished multipart uploads
    and noncurrent versions included, as the platform's usage sweep last
    read it (every 15 minutes). Absent until the bucket has a reading less
    than an hour old."""

    source: ResourceOrigin | None = None

    status_message: str | None = None

    zone_name: str | None = None
    """The zone's display name, from the backend catalogue — present even
    while the zone is not granted (and so absent from the zone list).
    Absent when no backend serves the zone any more."""

    zone_tier: str | None = None
    """The zone backend's free-form tier label (`spec.tier`), from the same
    catalogue; absent when it has none or no backend serves the zone."""
