# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class WriteFileRequest(BaseModel):
    """The `WriteFileRequest` object."""

    content: str

    path: str

    base_hash: str | None | Unset = UNSET
    """Hash the client loaded. The write is rejected with 409 if the on-disk file
    has diverged since (the agent or terminal edited it). Omit to force-write."""

    repo: str | None | Unset = UNSET
    """Clone directory of the repository `path` is relative to. Absent = the
    primary repository."""
