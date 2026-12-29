# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .test_image_pull_failure import TestImagePullFailure


@dataclasses.dataclass(kw_only=True)
class TestImagePullResponse(BaseModel):
    """Result of an interactive image-pull credential test."""

    ok: bool
    """`true` when the registry returned a manifest, `false` for any
    structured pull failure (auth, not found, tag not found, network, …)."""

    failure: TestImagePullFailure | None = None

    resolved_digest: str | None = None
    """Manifest digest reported by the registry, e.g. `sha256:…`. Present when
    `ok` is `true`."""
