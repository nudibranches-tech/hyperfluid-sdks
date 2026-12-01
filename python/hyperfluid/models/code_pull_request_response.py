# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodePullRequestResponse(BaseModel):
    """The `CodePullRequestResponse` object."""

    branch: str
    """The working branch that was pushed."""

    repository: str

    url: str

    number: int | None = None
