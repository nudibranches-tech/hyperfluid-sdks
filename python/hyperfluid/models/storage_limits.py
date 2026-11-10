# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StorageLimits(BaseModel):
    """Granular volume limits of an organization: on a plan
    (`quota_profiles.storage_limits`) and, merged per key on top of it, in the
    org's `custom_limits.storage_limits`. GiB values, `-1` = unlimited.

    Backend keys are backend ids (DNS-1123 labels). A key naming no backend of
    this cluster is inert: a plan is platform-wide. Product keys are the D5
    product names; only [`VolumeProduct::COUNTED`] products are accepted."""

    by_backend: dict[str, int] | None = None
    """GiB per backend id, every counted product together."""

    by_backend_product: dict[str, dict[str, int]] | None = None
    """GiB per product on one backend: `{ backend: { product: GiB } }`."""

    by_product: dict[str, int] | None = None
    """GiB per product, every backend together."""

    max_volume_gb: int | None = None
    """Largest single volume, in GiB (no instance/replica multiplier)."""

    max_volumes: int | None = None
    """Number of volumes (each instance, broker or per-replica claim counts)."""
