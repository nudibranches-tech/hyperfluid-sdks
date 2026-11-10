# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .scoped_bucket_request import ScopedBucketRequest, ScopedBucketRequestParam


@dataclasses.dataclass(kw_only=True)
class IssueScopedS3KeyRequest(BaseModel):
    """The `IssueScopedS3KeyRequest` object."""

    permissions: list[str]
    """The S3 verbs to grant, shared across every bucket in `scopes`, as
    permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset
    of the data-plane verbs; control-plane verbs are refused."""

    scopes: t.Sequence[ScopedBucketRequest | ScopedBucketRequestParam]
    """The buckets (and, per bucket, optional prefixes within it) the key is
    confined to. At least one is required. Every bucket here is resolved
    under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment)
    -- one zone, one Ceph tenant -- so they must all live in that one zone;
    the frontend enforces this by only offering same-zone buckets."""

    label: str | None | Unset = UNSET

    zone_id: str | None | Unset = UNSET


class _IssueScopedS3KeyRequestParamRequired(t.TypedDict):
    permissions: list[str]
    """The S3 verbs to grant, shared across every bucket in `scopes`, as
    permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset
    of the data-plane verbs; control-plane verbs are refused."""

    scopes: t.Sequence[ScopedBucketRequest | ScopedBucketRequestParam]
    """The buckets (and, per bucket, optional prefixes within it) the key is
    confined to. At least one is required. Every bucket here is resolved
    under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment)
    -- one zone, one Ceph tenant -- so they must all live in that one zone;
    the frontend enforces this by only offering same-zone buckets."""


class IssueScopedS3KeyRequestParam(_IssueScopedS3KeyRequestParamRequired, total=False):
    """The JSON of :class:`IssueScopedS3KeyRequest` as a dict, keyed by its JSON names: methods take either."""

    label: str | None

    zone_id: str | None
