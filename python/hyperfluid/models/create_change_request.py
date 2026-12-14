# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .change_kind import ChangeKind, ChangeKindLiteral
    from .start_from import StartFrom, StartFromLiteral


@dataclasses.dataclass(kw_only=True)
class CreateChangeRequest(BaseModel):
    """The `CreateChangeRequest` object."""

    start_from: StartFrom | StartFromLiteral

    title: str

    why: str

    kind: ChangeKind | ChangeKindLiteral | None | Unset = UNSET

    sentence: str | None | Unset = UNSET
    """What the expert wants, in their words; required by `assist`."""

    slug: str | None | Unset = UNSET
    """The folder of the Change under `openspec/changes/`; made from the title when absent."""


class _CreateChangeRequestParamRequired(t.TypedDict):
    start_from: StartFrom | StartFromLiteral

    title: str

    why: str


class CreateChangeRequestParam(_CreateChangeRequestParamRequired, total=False):
    """The JSON of :class:`CreateChangeRequest` as a dict, keyed by its JSON names: methods take either."""

    kind: ChangeKind | ChangeKindLiteral | None

    sentence: str | None
    """What the expert wants, in their words; required by `assist`."""

    slug: str | None
    """The folder of the Change under `openspec/changes/`; made from the title when absent."""
