# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .environment_map_node import EnvironmentMapNode
    from .service_link_response import ServiceLinkResponse


@dataclasses.dataclass(kw_only=True)
class EnvironmentMapResponse(BaseModel):
    """The whole environment map for a harbor: nodes (services) + edges (links),
    built from a single SQL query."""

    links: list[ServiceLinkResponse]

    services: list[EnvironmentMapNode]
