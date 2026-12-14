# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .part_kind import PartKind


@dataclasses.dataclass(kw_only=True)
class PartDecl(BaseModel):
    """A Part as the repository declares it."""

    kind: PartKind

    name: str

    path: str
    """Its directory, relative to the product's path."""

    slug: str
