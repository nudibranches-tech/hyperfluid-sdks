# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BifrostInfoResponse(BaseModel):
    """Bifrost connection endpoints, resolved from the console's configured Bifrost
    addresses (the external REST URL and pgwire endpoint)."""

    graphql_url_template: str
    """GraphQL URL template — substitute a DataDock id for `{data_dock_id}`."""

    pgwire_endpoint: str
    """PostgreSQL wire-protocol endpoint as `host:port`."""

    rest_url: str
    """REST / OpenAPI base URL (e.g. `https://bifrost.example.com`)."""
