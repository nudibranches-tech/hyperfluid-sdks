# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .layer import Layer, LayerLiteral


@dataclasses.dataclass(kw_only=True)
class CommentRequest(BaseModel):
    """A comment on a Change: about the whole Change, one layer, or one Spec item."""

    body: str
    """1 to 4000 characters once trimmed."""

    item: str | None | Unset = UNSET
    """The key of the Spec item it is about (`<node>/<kind>/<id>`), when it is about one."""

    layer: Layer | LayerLiteral | None | Unset = UNSET


class _CommentRequestParamRequired(t.TypedDict):
    body: str
    """1 to 4000 characters once trimmed."""


class CommentRequestParam(_CommentRequestParamRequired, total=False):
    """The JSON of :class:`CommentRequest` as a dict, keyed by its JSON names: methods take either."""

    item: str | None
    """The key of the Spec item it is about (`<node>/<kind>/<id>`), when it is about one."""

    layer: Layer | LayerLiteral | None
