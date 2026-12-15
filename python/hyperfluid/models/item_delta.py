# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_drafted import AiDrafted
    from .delta_op import DeltaOp
    from .layer import Layer


@dataclasses.dataclass(kw_only=True)
class ItemDelta(BaseModel):
    """One item that differs between two Specs read from git: its hash before and after, which is what
    approvals bind to (ADR-0060 D7). Edges are items."""

    key: str

    layer: Layer

    op: DeltaOp

    ai_drafted: AiDrafted | None = None

    body_after: t.Any = None
    """The item as the Change leaves it (absent for an item it removes)."""

    body_before: t.Any = None
    """The item as it was before (absent for an item the Change adds): what the before/after of
    the item drawer shows, field by field."""

    hash_after: str | None = None

    hash_before: str | None = None

    path: str | None = None
    """Where it is written (`openspec/specs/<feature>/spec.md`, or the Change's delta file): the
    feature it belongs to."""

    title: str | None = None
    """The item in words: as the Change leaves it, or as it was for an item it removes."""

    title_before: str | None = None
    """The words it had before, when the Change rewrote them."""
