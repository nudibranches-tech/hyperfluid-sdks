# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tagged_kind_count import TaggedKindCount


@dataclasses.dataclass(kw_only=True)
class TagRewriteResponse(BaseModel):
    """The `TagRewriteResponse` object."""

    dry_run: bool

    skipped: list[TaggedKindCount]
    """Resources carrying a tag the caller may read but not edit, left as
    they are, per kind. Resources the caller cannot read are never counted."""

    updated: list[TaggedKindCount]
    """Resources changed (or, for a dry run, that would change), per kind."""
