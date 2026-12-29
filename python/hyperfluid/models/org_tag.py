# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tagged_kind_count import TaggedKindCount


@dataclasses.dataclass(kw_only=True)
class OrgTag(BaseModel):
    """One tag of the organization, as the caller may read it."""

    kinds: list[TaggedKindCount]
    """The same count per kind, in kind order."""

    tag: str

    total: int
    """Distinct resources the caller can read that carry it."""

    key: str | None = None
    """The part before the first `:`, when the tag reads as key:value."""

    value: str | None = None
    """The part after the first `:`, when the tag reads as key:value."""
