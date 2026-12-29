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
    built from a single SQL query. Only the services the caller may read are
    listed, and only the links with an end among them."""

    links: list[ServiceLinkResponse]

    services: list[EnvironmentMapNode]
