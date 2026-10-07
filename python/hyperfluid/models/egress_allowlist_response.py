# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressAllowlistResponse(BaseModel):
    """An `EgressAllowlist` CR as returned by the harbor-scoped egress-allowlists API."""

    fqdns: list[str]

    name: str
    """Kubernetes CRD name — the identifier referenced from
    `DevWorkstation.spec.network.allowlists`."""

    created_at: str | None = None
    """RFC 3339 creation timestamp, straight off `metadata.creationTimestamp`
    (same string-passthrough as `buckets::HFBucketView::created_at` — avoids
    a `k8s_openapi::jiff` <-> `chrono` conversion for a display-only field)."""

    description: str | None = None

    display_name: str | None = None
