# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_origin import ResourceOrigin


@dataclasses.dataclass(kw_only=True)
class HfBucketView(BaseModel):
    """The `HFBucketView` object."""

    harbor_name: str

    name: str

    namespace: str

    ready: bool
    """True when the operator has marked the bucket as Ready in `.status`."""

    zone_id: str
    """Storage zone the bucket lives in (`"default"` for the primary)."""

    created_at: str | None = None
    """RFC 3339 timestamp of when the HFBucket CR was created in the cluster."""

    source: ResourceOrigin | None = None

    status_message: str | None = None
