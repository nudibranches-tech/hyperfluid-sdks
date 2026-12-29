# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tagged_kind import TaggedKind


@dataclasses.dataclass(kw_only=True)
class TaggedKindCount(BaseModel):
    """How many resources of one kind carry a tag, or were changed by a rewrite."""

    count: int

    kind: TaggedKind
