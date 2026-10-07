# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_type import ObjectType
    from .property_definition import PropertyDefinition


@dataclasses.dataclass(kw_only=True)
class ObjectTypeWithProperties(BaseModel):
    """[`ObjectType`] plus its [`PropertyDefinition`]s — what `get_object_type`
    returns, so a single call gets the whole shape of the type."""

    object_type: ObjectType

    properties: list[PropertyDefinition]
