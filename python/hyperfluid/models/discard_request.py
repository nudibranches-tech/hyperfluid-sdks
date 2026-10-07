# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DiscardRequest(BaseModel):
    """The `DiscardRequest` object."""

    path: str
    """Repo-relative path to revert (`git checkout -- <path>`)."""
