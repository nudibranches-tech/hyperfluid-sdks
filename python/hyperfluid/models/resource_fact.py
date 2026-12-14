# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ygg_resource_kind import YggResourceKind


@dataclasses.dataclass(kw_only=True)
class ResourceFact(BaseModel):
    """A resource of the app, by kind and id."""

    id: str

    kind: YggResourceKind
