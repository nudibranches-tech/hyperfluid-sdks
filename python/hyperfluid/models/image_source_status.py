# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .available_image import AvailableImage
    from .resolved_image import ResolvedImage


@dataclasses.dataclass(kw_only=True)
class ImageSourceStatus(BaseModel):
    """Current state of a Git image source. History lives in the console
    database, never here."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "entry_hash": "entryHash",
        "file_sha": "fileSha",
        "last_applied_at": "lastAppliedAt",
        "last_attempt_at": "lastAttemptAt",
        "last_observed_check_requested_at": "lastObservedCheckRequestedAt",
        "last_observed_sync_requested_at": "lastObservedSyncRequestedAt",
        "last_synced_at": "lastSyncedAt",
        "resolved_ref": "resolvedRef",
        "sync_policy_reason": "syncPolicyReason",
    }

    available: AvailableImage | None = None

    entry_hash: str | None = None
    """sha256 of the resolved entry; only a change rolls the app out."""

    error: str | None = None
    """Why the last check failed. Cleared by the next successful one."""

    etag: str | None = None
    """ETag sent as `If-None-Match` on the next check."""

    file_sha: str | None = None
    """Provider blob SHA of the whole file."""

    last_applied_at: str | None = None
    """Last time `entryHash` changed and the app rolled out (RFC 3339)."""

    last_attempt_at: str | None = None
    """Last check attempt (RFC 3339), successful or not."""

    last_observed_check_requested_at: str | None = None
    """`hyperfluid.nudibranches.tech/check-requested-at` annotation the
    operator last acted on."""

    last_observed_sync_requested_at: str | None = None
    """`hyperfluid.nudibranches.tech/sync-requested-at` annotation the
    operator last acted on."""

    last_synced_at: str | None = None
    """Last successful check (RFC 3339), changed or not."""

    resolved: ResolvedImage | None = None

    resolved_ref: str | None = None
    """Branch name, or the tag the pattern selected."""

    revision: str | None = None
    """Commit the applied entry came from."""

    sync_policy_reason: str | None = None
    """Why the source is checked as manual although it asks for automatic
    sync, e.g. the organization turned automatic sync off."""
