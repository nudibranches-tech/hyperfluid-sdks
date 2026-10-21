# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateHfBucketRequest(BaseModel):
    """The `CreateHFBucketRequest` object."""

    name: str
    """On an `s3`-driver zone this is the suffix only: the console prepends
    the organization's prefix (ADR-0048 D6) before anything is created."""

    quota_gb: int | None | Unset = UNSET
    """Per-bucket quota in GB, at least 1. Omit it to take the organization's
    default per-bucket quota on the zone. A quota above the ceiling of the
    organization's grant on the zone's backend is refused (403), never
    lowered (ADR-0048 D4)."""

    sensitivity: str | None | Unset = UNSET
    """Data classification (ADR-0048 D3, decision 13). `High` is refused when
    the zone's resolved backend perimeter is `Outside` the customer's
    certified perimeter. `None` means "unset / low default"."""

    zone_id: str | None | Unset = UNSET
    """Storage zone the bucket lands in; omit for the primary. A non-default
    value must be a zone the org has enabled."""
