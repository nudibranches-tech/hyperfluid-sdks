# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class WriteFileRequest(BaseModel):
    """The `WriteFileRequest` object."""

    content: str

    path: str

    base_hash: str | None | Unset = UNSET
    """Hash the client loaded. The write is rejected with 409 if the on-disk file
    has diverged since (the agent or terminal edited it). Omit to force-write."""

    create_only: bool | None = None
    """Create a NEW file: the write is rejected with 409 when anything already
    exists at `path`, so "new file" in the tree can never clobber a file the
    listing does not show (an ignored `.env`, say)."""

    repo: str | None | Unset = UNSET
    """Clone directory of the repository `path` is relative to. Absent = the
    primary repository."""


class _WriteFileRequestParamRequired(t.TypedDict):
    content: str

    path: str


class WriteFileRequestParam(_WriteFileRequestParamRequired, total=False):
    """The JSON of :class:`WriteFileRequest` as a dict, keyed by its JSON names: methods take either."""

    base_hash: str | None
    """Hash the client loaded. The write is rejected with 409 if the on-disk file
    has diverged since (the agent or terminal edited it). Omit to force-write."""

    create_only: bool
    """Create a NEW file: the write is rejected with 409 when anything already
    exists at `path`, so "new file" in the tree can never clobber a file the
    listing does not show (an ignored `.env`, say)."""

    repo: str | None
    """Clone directory of the repository `path` is relative to. Absent = the
    primary repository."""
