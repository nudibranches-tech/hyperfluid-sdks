# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnableSqlEngineResponse(BaseModel):
    """Response for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`."""

    data_dock_slug: str
    """Slug of the data dock that was created."""

    catalog_name: str | None = None
    """Name of the Iceberg catalog that was created, or `null` when `seed_demo_catalog` was
    `false`."""

    demo_bucket_conflict: str | None = None
    """Set when the demo bucket name is already taken by a
    DIFFERENT (harbor, zone) — the slug of the harbor that actually owns
    it. The demo catalog is skipped (no catalog, best-effort), but the
    `/enable` call itself still succeeds. `null` on a clean create, or on
    an idempotent re-run of this harbor's own `default`-zone demo bucket."""
