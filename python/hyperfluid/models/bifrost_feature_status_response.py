# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostFeatureStatusResponse(BaseModel):
    """The `BifrostFeatureStatusResponse` object."""

    full_text_search_enabled: bool

    graphql_enabled: bool

    mcp_enabled: bool

    openapi_enabled: bool

    postgresql_enabled: bool

    vector_search_enabled: bool
