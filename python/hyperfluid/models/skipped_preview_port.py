# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SkippedPreviewPort(BaseModel):
    """A listening port the daemon deliberately did not offer. Diagnostics for the
    UI ("bound to 127.0.0.1 only" / "does not speak HTTP"); never previewable."""

    port: int

    reason: str
    """`loopback_only` | `not_http` today, free-form by contract: render an
    unrecognised value with a default branch rather than assuming a closed
    set (a pod keeps the daemon image it was created with)."""
