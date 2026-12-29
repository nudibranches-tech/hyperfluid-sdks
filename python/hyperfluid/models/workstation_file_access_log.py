# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workstation_file_op import WorkstationFileOp


@dataclasses.dataclass(kw_only=True)
class WorkstationFileAccessLog(BaseModel):
    """Audit payload for one IDE file operation on a dev workstation, recorded
    while the organization is in audit mode."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    bytes_: int
    """Bytes that moved: the file read, the body written or uploaded, the
    archive downloaded, the preview text a search returned. 0 when none
    moved (a delete, a move)."""

    op: WorkstationFileOp

    repo: str
    """The clone dir the path is relative to."""

    resource_id: str
    """Id of the workstation."""

    workstation_id: UUID

    workstation_name: str

    matches: int | None = None
    """`search` only: how many matches were returned."""

    path: str | None = None
    """Repo-relative path acted on (the source of a move). Absent for a
    search, which names no path."""

    q_sha256: str | None = None
    """`search` only: sha256 of the query text."""

    sha256: str | None = None
    """sha256 of those bytes, when they are known."""

    to_path: str | None = None
    """`move` only: where the entry went."""

    to_repo: str | None = None
    """`move` only: the clone dir the entry went to."""
