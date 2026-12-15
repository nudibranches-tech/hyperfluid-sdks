# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ProposedItemRef(BaseModel):
    """A Spec edit the Builder proposed, as the activity recorded it."""

    capability: str
    """The feature it is written in."""

    kind: str
    """`need`, `rule`, `example`, `access`…"""

    op: str
    """`add`, `modify` or `remove`."""

    id: str | None = None
    """The item's id; absent for an add (it gets one when it is kept)."""
