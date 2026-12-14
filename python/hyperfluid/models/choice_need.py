# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ygg_resource_kind import YggResourceKind


@dataclasses.dataclass(kw_only=True)
class ChoiceNeed(BaseModel):
    """A resource a choice would need, as the reader names it."""

    kind: YggResourceKind

    purpose: str | None = None
    """For a `model`: what it is for (`chat`, `embeddings`, `ocr`, `vision`)."""
