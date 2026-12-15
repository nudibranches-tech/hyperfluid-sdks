# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .example import Example
    from .item_kind import ItemKind


@dataclasses.dataclass(kw_only=True)
class TestedItem(BaseModel):
    """A Spec item a test of the Build proves, as the Spec at the built commit states it."""

    id: str

    key: str
    """`<node>/<kind>/<id>`, as `BuildTest.item_keys` names it."""

    kind: ItemKind

    title: str

    capability: str | None = None
    """The feature it is written in, as the Spec page names it (`?capability=`)."""

    example: Example | None = None

    rule: str | None = None
    """The Rule's text, when the item is a Rule."""
