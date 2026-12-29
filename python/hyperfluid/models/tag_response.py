# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .platform import Platform
    from .scan_summary import ScanSummary


@dataclasses.dataclass(kw_only=True)
class TagResponse(BaseModel):
    """One tag with its manifest digest, best-effort size, and platforms."""

    digest: str
    """The manifest content digest (`Docker-Content-Digest`). Empty if the
    registry did not return one."""

    size_bytes: int
    """Best-effort stored size of the tag in bytes (`config.size + Σ layers[].size`).
    For a multi-arch index/manifest-list this is the **sum across platforms**,
    deduped by blob digest so a shared layer counts once, with buildx
    attestation manifests excluded. A child-manifest fetch failure degrades
    that child to `0` — hence best-effort, and marked approximate in the usage
    view's `byte_usage_pending`."""

    tag: str

    image_created_at: datetime | None = None
    """When the image was **built** — the `created` field of its config blob."""

    platforms: list[Platform] | None = None
    """The `os`/`architecture` platforms this tag resolves to (Docker-Hub
    style). For a multi-arch tag this lists every platform in the index; for
    a single-arch tag it is the one platform read off the config blob, or
    empty if that best-effort lookup failed. Never fails the tag listing."""

    scan: ScanSummary | None = None
