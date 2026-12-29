# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .tags_rewrite_kind_count import TagsRewriteKindCount


@dataclasses.dataclass(kw_only=True)
class TagsRewriteLog(BaseModel):
    """Audit payload for a rename, merge or delete of a tag across the
    organization. No resource is named: the counts are those
    the caller's own scope let through."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    action: str
    """`rename`, `merge` or `delete`."""

    from_: list[str]
    """The tags removed."""

    skipped: list[TagsRewriteKindCount]
    """Resources the caller may read but not edit, left as they were, per kind."""

    updated: list[TagsRewriteKindCount]
    """Resources changed, per kind."""

    to: str | None = None
    """The tag put in their place; absent for a delete."""
