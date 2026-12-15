# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunCommits(BaseModel):
    """A range of commits of a branch, `base` excluded."""

    base: str

    head: str
