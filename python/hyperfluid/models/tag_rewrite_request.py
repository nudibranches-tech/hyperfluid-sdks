# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .tag_rewrite_action import TagRewriteAction, TagRewriteActionLiteral


@dataclasses.dataclass(kw_only=True)
class TagRewriteRequest(BaseModel):
    """A rename, merge or delete of tags on every resource the caller may edit."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    action: TagRewriteAction | TagRewriteActionLiteral

    from_: list[str]
    """The tags to replace: one for a rename or a delete, 2 to 20 for a merge.
    Any stored tag, whatever the tag rule says of it."""

    dry_run: bool | None = None
    """Count what would change without writing anything."""

    to: str | None | Unset = UNSET
    """The tag put in their place: required for a rename (different from
    `from`) and a merge (it may be one of `from`), absent for a delete. It
    must pass the tag rule, reserved forms included."""


_TagRewriteRequestParamRequired = t.TypedDict(
    "_TagRewriteRequestParamRequired",
    {
        "action": "TagRewriteAction | TagRewriteActionLiteral",
        "from": "list[str]",
    },
)


class _TagRewriteRequestParamOptional(t.TypedDict, total=False):
    dry_run: bool
    to: str | None


class TagRewriteRequestParam(
    _TagRewriteRequestParamRequired, _TagRewriteRequestParamOptional
):
    """The JSON of :class:`TagRewriteRequest` as a dict, keyed by its JSON names: methods take either."""
