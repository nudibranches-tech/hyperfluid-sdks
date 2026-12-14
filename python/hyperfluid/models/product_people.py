# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .product_person import ProductPerson
    from .team import Team


@dataclasses.dataclass(kw_only=True)
class ProductPeople(BaseModel):
    """Who is on a product: the people of its two teams."""

    people: list[ProductPerson]
    """The people of the owner team, then the technical team's."""

    owner_team: Team | None = None

    technical_team: Team | None = None
