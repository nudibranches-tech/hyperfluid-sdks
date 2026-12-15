# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_settings import CatalogSettings
    from .node import Node
    from .product_summary import ProductSummary
    from .team import Team


@dataclasses.dataclass(kw_only=True)
class Home(BaseModel):
    """What `GET home` returns: the caller's teams and everything of the catalog."""

    can_change_settings: bool
    """The caller may change the settings, the AI model among them: "Configure a model" is offered
    to them, and a short note to everyone else. The service leaves it unset, the route sets it."""

    can_create_team: bool
    """The caller may create a team: "Create the team for this product" is offered, else a caller
    in no team is told to ask an administrator."""

    nodes: list[Node]
    """Every group, product and part, by name."""

    products: list[ProductSummary]

    settings: CatalogSettings

    suggest_solo: bool
    """The caller may change the settings, is the only member of the organization, and the catalog
    has no product yet: the New product form suggests the Solo preset. Never set once the
    preset is Solo. The service leaves it unset: the route sets it, because it costs a read of
    the organization's members that [`Home::solo_candidate`] spares every other visit."""

    teams: list[Team]
