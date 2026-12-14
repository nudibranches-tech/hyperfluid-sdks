# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .version_need import VersionNeed, VersionNeedParam


@dataclasses.dataclass(kw_only=True)
class DraftVersion(BaseModel):
    """One version of the app the Assistant suggests: what it is for, what it does, the capabilities
    it adds and what it needs on top of the versions before it."""

    capabilities: list[str]
    """The slugs of the capabilities it adds."""

    n: int
    """1, 2 or 3."""

    title: str
    """What it is for, in a few words."""

    does: list[str] | None = None
    """What a person can do with it: two or three short phrases."""

    needs: list[VersionNeed] | None = None
    """What it needs that the versions before it do not have."""

    summary: str | None = None


class _DraftVersionParamRequired(t.TypedDict):
    capabilities: list[str]
    """The slugs of the capabilities it adds."""

    n: int
    """1, 2 or 3."""

    title: str
    """What it is for, in a few words."""


class DraftVersionParam(_DraftVersionParamRequired, total=False):
    """The JSON of :class:`DraftVersion` as a dict, keyed by its JSON names: methods take either."""

    does: list[str]
    """What a person can do with it: two or three short phrases."""

    needs: t.Sequence[VersionNeed | VersionNeedParam]
    """What it needs that the versions before it do not have."""

    summary: str
