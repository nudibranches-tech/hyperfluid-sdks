# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MessagePartTextVariant(BaseModel):
    """Prose (markdown)."""

    kind: t.Literal["text"] = "text"

    text: str

    id: str | None = None
    """opencode part id (`prt_...`). Optional for back-compat: rows from an
    older BFF omit it and the reducer falls back to append-only ordering."""
