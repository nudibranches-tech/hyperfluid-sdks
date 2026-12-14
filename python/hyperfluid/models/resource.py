# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .previews_choice import PreviewsChoice, PreviewsChoiceLiteral
    from .ygg_resource_kind import YggResourceKind, YggResourceKindLiteral


@dataclasses.dataclass(kw_only=True)
class Resource(BaseModel):
    """A piece of infrastructure a part needs, in the platform's own kinds."""

    id: str

    kind: YggResourceKind

    name: str

    part: str
    """The slug of the part that owns it."""

    config: dict[str, t.Any] | None = None

    existing: str | None = None
    """The organization's existing resource (name or id) this one attaches instead of having one
    made: never deleted by Yggdrasil, only detached (`postgres`, `bucket`)."""

    previews: PreviewsChoice | None = None


class _ResourceParamRequired(t.TypedDict):
    id: str

    kind: YggResourceKind | YggResourceKindLiteral

    name: str

    part: str
    """The slug of the part that owns it."""


class ResourceParam(_ResourceParamRequired, total=False):
    """The JSON of :class:`Resource` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, t.Any] | None

    existing: str | None
    """The organization's existing resource (name or id) this one attaches instead of having one
    made: never deleted by Yggdrasil, only detached (`postgres`, `bucket`)."""

    previews: PreviewsChoice | PreviewsChoiceLiteral | None
