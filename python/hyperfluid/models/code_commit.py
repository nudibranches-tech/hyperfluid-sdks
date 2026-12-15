# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeCommit(BaseModel):
    """One commit, with who wrote it and for whom."""

    author_email: str

    author_name: str
    """Empty when the forge does not say."""

    console_write: bool
    """The console wrote it for the person who is its author (a Spec edit, a merge of `main`)."""

    message: str

    sha: str

    subject: str
    """The first line of the message."""

    additions: int | None = None
    """Lines it added and removed; `None` when the forge does not count them."""

    authored_at: datetime | None = None

    deletions: int | None = None

    on_behalf_of: str | None = None
    """The person a Builder run wrote it for, from its `On-Behalf-Of` trailer."""

    run_id: UUID | None = None
    """The Builder run that wrote it, from its `Yggdrasil-Run` trailer."""
