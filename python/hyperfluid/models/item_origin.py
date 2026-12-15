# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .item_step import ItemStep
    from .release_ref import ReleaseRef


@dataclasses.dataclass(kw_only=True)
class ItemOrigin(BaseModel):
    """Where one item of the Spec comes from: every version that changed it up to the version read,
    oldest first, and the first release that ran it as it reads there in Production."""

    history: list[ItemStep]

    key: str
    """`<node>/<kind>/<id>`, as the items of the Spec are keyed."""

    live_since: ReleaseRef | None = None
