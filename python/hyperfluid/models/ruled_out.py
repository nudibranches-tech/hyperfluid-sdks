# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RuledOut(BaseModel):
    """The `RuledOut` object."""

    statement: str
    """At most 200 characters."""

    step: int
