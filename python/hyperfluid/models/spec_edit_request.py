# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .item_edit import ItemEdit, ItemEditParam


@dataclasses.dataclass(kw_only=True)
class SpecEditRequest(BaseModel):
    """Edits of the Spec, into a draft."""

    edits: t.Sequence[ItemEdit | ItemEditParam]

    change_id: UUID | None | Unset = UNSET
    """The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the
    first edit."""

    new_change: bool | None = None
    """Start a new draft for these edits ("New change")."""


class _SpecEditRequestParamRequired(t.TypedDict):
    edits: t.Sequence[ItemEdit | ItemEditParam]


class SpecEditRequestParam(_SpecEditRequestParamRequired, total=False):
    """The JSON of :class:`SpecEditRequest` as a dict, keyed by its JSON names: methods take either."""

    change_id: UUID | None
    """The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the
    first edit."""

    new_change: bool
    """Start a new draft for these edits ("New change")."""
