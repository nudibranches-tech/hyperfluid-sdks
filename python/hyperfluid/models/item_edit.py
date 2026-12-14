# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_kind import EditKind, EditKindLiteral
    from .edit_op import EditOp, EditOpLiteral


@dataclasses.dataclass(kw_only=True)
class ItemEdit(BaseModel):
    """One edit of one item. `body` is the item as the caller wants it, by kind:
    Need `{text, shall}`, Rule `{text}`, Example `{need, rules, given, when, then, title?}`,
    Access `{role, entity, actions}`, Entity `{label, fields, id?}` (each field `{label, kind,
    required?, values?, refers_to?, id?}`), Decision `{title, text?, status}`, Resource `{id, part,
    kind, name, config?, existing?, previews?}` (as `resources.yaml` writes it; a modify keeps its
    id and its kind)."""

    capability: str
    """The capability (`specs/<capability>/`) the item is written in."""

    kind: EditKind

    op: EditOp

    body: t.Any = None

    expected_hash: str | None = None
    """The item's hash as the caller read it: an item that changed since is 409 `item_moved`."""

    item_id: str | None = None
    """The item to modify or remove; absent for an add, which gets the next display id."""


class _ItemEditParamRequired(t.TypedDict):
    capability: str
    """The capability (`specs/<capability>/`) the item is written in."""

    kind: EditKind | EditKindLiteral

    op: EditOp | EditOpLiteral


class ItemEditParam(_ItemEditParamRequired, total=False):
    """The JSON of :class:`ItemEdit` as a dict, keyed by its JSON names: methods take either."""

    body: t.Any

    expected_hash: str | None
    """The item's hash as the caller read it: an item that changed since is 409 `item_moved`."""

    item_id: str | None
    """The item to modify or remove; absent for an add, which gets the next display id."""
