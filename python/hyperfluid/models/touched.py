# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .layer import Layer, LayerLiteral
    from .touched_item import TouchedItem, TouchedItemParam


@dataclasses.dataclass(kw_only=True)
class Touched(BaseModel):
    """A node the Change touches, in which layers, and which items."""

    items: list[TouchedItem]

    layers: list[Layer]

    node: str


class TouchedParam(t.TypedDict):
    """The JSON of :class:`Touched` as a dict, keyed by its JSON names: methods take either."""

    items: t.Sequence[TouchedItem | TouchedItemParam]

    layers: t.Sequence[Layer | LayerLiteral]

    node: str
