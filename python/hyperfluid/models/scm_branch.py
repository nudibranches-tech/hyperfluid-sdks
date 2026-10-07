# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScmBranch(BaseModel):
    """A branch the user can pick after settling on a repo."""

    name: str

    protected: bool
