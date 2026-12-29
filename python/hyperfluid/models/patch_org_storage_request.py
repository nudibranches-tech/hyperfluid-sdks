# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchOrgStorageRequest(BaseModel):
    """The `PatchOrgStorageRequest` object."""

    default_per_bucket_quota_gb: int | None | Unset = UNSET
    """New default per-bucket quota in GB. Applied to *new* buckets."""

    freeze_writes: bool | None | Unset = UNSET
    """Org-wide kill switch. `true` denies all mutating S3 ops across the org
    until flipped back. Reads stay unaffected."""

    rgw_instances: int | None | Unset = UNSET
    """Object storage gateway replicas."""

    storage_quota_gb: int | None | Unset = UNSET
    """Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit."""


class PatchOrgStorageRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchOrgStorageRequest` as a dict, keyed by its JSON names: methods take either."""

    default_per_bucket_quota_gb: int | None
    """New default per-bucket quota in GB. Applied to *new* buckets."""

    freeze_writes: bool | None
    """Org-wide kill switch. `true` denies all mutating S3 ops across the org
    until flipped back. Reads stay unaffected."""

    rgw_instances: int | None
    """Object storage gateway replicas."""

    storage_quota_gb: int | None
    """Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit."""
