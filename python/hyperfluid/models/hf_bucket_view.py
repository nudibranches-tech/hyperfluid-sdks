# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_tags_view import BucketTagsView
    from .resource_origin import ResourceOrigin


@dataclasses.dataclass(kw_only=True)
class HfBucketView(BaseModel):
    """The `HFBucketView` object."""

    harbor_name: str

    name: str

    namespace: str

    ready: bool
    """True when the platform has marked the bucket as Ready in `.status`."""

    zone_id: str
    """Storage zone the bucket lives in (`"default"` for the primary)."""

    created_at: str | None = None
    """RFC 3339 timestamp of when the bucket was created."""

    deleting: bool | None = None
    """True once the bucket is being deleted and is not gone yet: whatever `ready` says, the bucket
    is on its way out."""

    object_count: int | None = None
    """Object count from the same reading. Absent likewise."""

    quota_gb: int | None = None
    """The quota applied to the bucket, in GB: its own, otherwise its storage
    zone's default, capped by the organization's grant on that zone. Absent
    when there is none, or when the zone's default could not be read."""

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

    tags: BucketTagsView | None = None

    zone_name: str | None = None
    """The zone's display name, from the backend catalogue — present even
    while the zone is not granted (and so absent from the zone list).
    Absent when no backend serves the zone any more."""

    zone_tier: str | None = None
    """The zone backend's free-form tier label (`spec.tier`), from the same
    catalogue; absent when it has none or no backend serves the zone."""
