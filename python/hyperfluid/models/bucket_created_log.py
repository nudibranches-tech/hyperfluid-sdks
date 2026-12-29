# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BucketCreatedLog(BaseModel):
    """Audit payload of a bucket creation: who created it, where, and with what.
    Tag keys are recorded, never their values."""

    actor: str
    """`user:<user id>` or `sa:<client id>`."""

    bucket: str

    harbor: str

    object_lock: bool

    origin: str
    """`console` (the console and its API) or `s3` (the S3 endpoint)."""

    resource_id: str
    """What every grant on the bucket names: `<environment slug>/<object
    name>`; named `resource_id` so the audit-log API's filter reaches it."""

    versioning_enabled: bool

    zone_id: str

    lifecycle_rule_ids: list[str] | None = None

    object_lock_mode: str | None = None
    """`GOVERNANCE` or `COMPLIANCE`, when a default retention was set."""

    object_lock_retention_days: int | None = None

    object_lock_retention_years: int | None = None

    quota_gb: int | None = None

    sensitivity: str | None = None

    tag_keys: list[str] | None = None
