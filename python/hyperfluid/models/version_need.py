# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ygg_resource_kind import YggResourceKind, YggResourceKindLiteral


@dataclasses.dataclass(kw_only=True)
class VersionNeed(BaseModel):
    """Something a version needs from the platform, in everyday words."""

    kind: YggResourceKind

    purpose: str
    """What it is, as the person reads it ("A database for the team")."""

    model: str | None = None
    """What a model is for: `chat`, `embeddings`, `ocr` or `vision` (`chat` when absent). Only for
    a model."""

    why: str | None = None
    """Why the version needs it, in one short sentence."""


class _VersionNeedParamRequired(t.TypedDict):
    kind: YggResourceKind | YggResourceKindLiteral

    purpose: str
    """What it is, as the person reads it ("A database for the team")."""


class VersionNeedParam(_VersionNeedParamRequired, total=False):
    """The JSON of :class:`VersionNeed` as a dict, keyed by its JSON names: methods take either."""

    model: str | None
    """What a model is for: `chat`, `embeddings`, `ocr` or `vision` (`chat` when absent). Only for
    a model."""

    why: str
    """Why the version needs it, in one short sentence."""
