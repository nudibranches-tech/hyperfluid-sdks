# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_file import WorkstationFile


@dataclasses.dataclass(kw_only=True)
class WorkstationFileFindResponse(BaseModel):
    """The files of one clone whose path matches the query."""

    matches: list[WorkstationFile]
    """Repo-relative paths, in the order git lists them (the client ranks)."""

    repo: str
    """The clone dir the paths are relative to."""

    truncated: bool
    """More files matched than `limit`."""
