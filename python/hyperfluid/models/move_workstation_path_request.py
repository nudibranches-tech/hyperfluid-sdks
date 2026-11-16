# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class MoveWorkstationPathRequest(BaseModel):
    """Rename or move a file or folder, inside one clone or between two."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: str
    """Repo-relative path of the entry to move."""

    to: str
    """Repo-relative path it should have afterwards (its new name included)."""

    overwrite: bool | None = None
    """Replace `to` when it is a file and `from` is a file too. Otherwise
    anything already at `to` is a 409."""

    repo: str | None | Unset = UNSET
    """Clone directory `from` is relative to. Absent = the primary repository."""

    to_repo: str | None | Unset = UNSET
    """Clone directory `to` is relative to. Absent = the same clone as `from`."""


_MoveWorkstationPathRequestParamRequired = t.TypedDict(
    "_MoveWorkstationPathRequestParamRequired",
    {
        "from": "str",
        "to": "str",
    },
)


class _MoveWorkstationPathRequestParamOptional(t.TypedDict, total=False):
    overwrite: bool
    repo: str | None
    to_repo: str | None


class MoveWorkstationPathRequestParam(
    _MoveWorkstationPathRequestParamRequired, _MoveWorkstationPathRequestParamOptional
):
    """The JSON of :class:`MoveWorkstationPathRequest` as a dict, keyed by its JSON names: methods take either."""
