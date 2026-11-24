# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .bucket_tag_input import BucketTagInput, BucketTagInputParam
    from .lifecycle_rule_input import LifecycleRuleInput, LifecycleRuleInputParam
    from .object_lock_input import ObjectLockInput, ObjectLockInputParam


@dataclasses.dataclass(kw_only=True)
class CreateHfBucketRequest(BaseModel):
    """The `CreateHFBucketRequest` object."""

    name: str
    """On an `s3`-driver zone this is the suffix only: the console prepends
    the organization's prefix (ADR-0048 D6) before anything is created."""

    lifecycle: (
        t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam] | None | Unset
    ) = UNSET
    """Lifecycle rules. Omitted or empty writes nothing. Needs
    `bucket:update`, plus `bucket:protection_update` for a rule that
    deletes previous versions or expires anything on a locked bucket."""

    object_lock: ObjectLockInput | ObjectLockInputParam | None | Unset = UNSET

    quota_gb: int | None | Unset = UNSET
    """Per-bucket quota in GB, at least 1. Omit it to take the organization's
    default per-bucket quota on the zone. A quota above the ceiling of the
    organization's grant on the zone's backend is refused (403), never
    lowered (ADR-0048 D4)."""

    sensitivity: str | None | Unset = UNSET
    """Data classification (ADR-0048 D3, decision 13). `High` is refused when
    the zone's resolved backend perimeter is `Outside` the customer's
    certified perimeter. `None` means "unset / low default"."""

    tags: t.Sequence[BucketTagInput | BucketTagInputParam] | None | Unset = UNSET
    """Bucket tags. Omitted or empty writes nothing. Needs `bucket:update`."""

    versioning: bool | None | Unset = UNSET
    """`true` turns object versioning on from the first write; omitted or
    `false` writes nothing. Needs `bucket:protection_update` on the
    bucket. Versioning cannot be removed later, only suspended."""

    zone_id: str | None | Unset = UNSET
    """Storage zone the bucket lands in; omit for the primary. A non-default
    value must be a zone the org has enabled."""


class _CreateHfBucketRequestParamRequired(t.TypedDict):
    name: str
    """On an `s3`-driver zone this is the suffix only: the console prepends
    the organization's prefix (ADR-0048 D6) before anything is created."""


class CreateHfBucketRequestParam(_CreateHfBucketRequestParamRequired, total=False):
    """The JSON of :class:`CreateHfBucketRequest` as a dict, keyed by its JSON names: methods take either."""

    lifecycle: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam] | None
    """Lifecycle rules. Omitted or empty writes nothing. Needs
    `bucket:update`, plus `bucket:protection_update` for a rule that
    deletes previous versions or expires anything on a locked bucket."""

    object_lock: ObjectLockInput | ObjectLockInputParam | None

    quota_gb: int | None
    """Per-bucket quota in GB, at least 1. Omit it to take the organization's
    default per-bucket quota on the zone. A quota above the ceiling of the
    organization's grant on the zone's backend is refused (403), never
    lowered (ADR-0048 D4)."""

    sensitivity: str | None
    """Data classification (ADR-0048 D3, decision 13). `High` is refused when
    the zone's resolved backend perimeter is `Outside` the customer's
    certified perimeter. `None` means "unset / low default"."""

    tags: t.Sequence[BucketTagInput | BucketTagInputParam] | None
    """Bucket tags. Omitted or empty writes nothing. Needs `bucket:update`."""

    versioning: bool | None
    """`true` turns object versioning on from the first write; omitted or
    `false` writes nothing. Needs `bucket:protection_update` on the
    bucket. Versioning cannot be removed later, only suspended."""

    zone_id: str | None
    """Storage zone the bucket lands in; omit for the primary. A non-default
    value must be a zone the org has enabled."""
