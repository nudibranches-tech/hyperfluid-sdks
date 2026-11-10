# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateFolderRequest(BaseModel):
    """The `CreateFolderRequest` object."""

    path: str
    """Repo-relative path of the folder to create; missing parents are created
    too."""

    repo: str | None | Unset = UNSET
    """Clone directory of the repository `path` is relative to. Absent = the
    primary repository."""


class _CreateFolderRequestParamRequired(t.TypedDict):
    path: str
    """Repo-relative path of the folder to create; missing parents are created
    too."""


class CreateFolderRequestParam(_CreateFolderRequestParamRequired, total=False):
    """The JSON of :class:`CreateFolderRequest` as a dict, keyed by its JSON names: methods take either."""

    repo: str | None
    """Clone directory of the repository `path` is relative to. Absent = the
    primary repository."""
