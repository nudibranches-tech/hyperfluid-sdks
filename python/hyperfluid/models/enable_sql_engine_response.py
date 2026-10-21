# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnableSqlEngineResponse(BaseModel):
    """Response for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.

    Returned immediately after the CRDs are applied; the operator reconciles
    asynchronously. `catalog_name` is `null` when `seed_demo_catalog` was
    `false`."""

    data_dock_slug: str
    """Slug of the DataDock CRD that was created."""

    catalog_name: str | None = None
    """Name of the Iceberg catalog CRD that was created, or `null` when
    `seed_demo_catalog` was `false`."""

    demo_bucket_conflict: str | None = None
    """ADR-0048 D6/P10: set when the demo bucket name is already taken by a
    DIFFERENT (harbor, zone) — the slug of the harbor that actually owns
    it. The demo catalog is skipped (no catalog, best-effort), but the
    `/enable` call itself still succeeds. `null` on a clean create, or on
    an idempotent re-run of this harbor's own `default`-zone demo bucket."""
