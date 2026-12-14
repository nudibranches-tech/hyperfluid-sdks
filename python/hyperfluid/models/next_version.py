# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .draft_spec import DraftSpec, DraftSpecParam
    from .draft_version import DraftVersion, DraftVersionParam


@dataclasses.dataclass(kw_only=True)
class NextVersion(BaseModel):
    """A later version kept with a product when its first version is built: the card the person saw
    and the part of the draft it adds, until they ask for it."""

    spec: DraftSpec

    version: DraftVersion


class NextVersionParam(t.TypedDict):
    """The JSON of :class:`NextVersion` as a dict, keyed by its JSON names: methods take either."""

    spec: DraftSpec | DraftSpecParam

    version: DraftVersion | DraftVersionParam
