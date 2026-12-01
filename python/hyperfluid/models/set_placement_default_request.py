# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .placement_product import PlacementProduct, PlacementProductLiteral


@dataclasses.dataclass(kw_only=True)
class SetPlacementDefaultRequest(BaseModel):
    """Body of `PUT .../placement-groups/defaults`: one product at one level."""

    product: PlacementProduct | PlacementProductLiteral

    group: str | None | Unset = UNSET
    """The group, or `shared-pool`. Null clears the default: the next level
    (organization, then platform) applies."""

    harbor: UUID | None | Unset = UNSET
    """Harbor id: a harbor-level default. Absent: organization level."""


class _SetPlacementDefaultRequestParamRequired(t.TypedDict):
    product: PlacementProduct | PlacementProductLiteral


class SetPlacementDefaultRequestParam(
    _SetPlacementDefaultRequestParamRequired, total=False
):
    """The JSON of :class:`SetPlacementDefaultRequest` as a dict, keyed by its JSON names: methods take either."""

    group: str | None
    """The group, or `shared-pool`. Null clears the default: the next level
    (organization, then platform) applies."""

    harbor: UUID | None
    """Harbor id: a harbor-level default. Absent: organization level."""
