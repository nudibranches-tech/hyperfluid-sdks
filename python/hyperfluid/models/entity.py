# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .field import Field, FieldParam


@dataclasses.dataclass(kw_only=True)
class Entity(BaseModel):
    """The `Entity` object."""

    fields: list[Field]

    id: str

    label: str


class EntityParam(t.TypedDict):
    """The JSON of :class:`Entity` as a dict, keyed by its JSON names: methods take either."""

    fields: t.Sequence[Field | FieldParam]

    id: str

    label: str
