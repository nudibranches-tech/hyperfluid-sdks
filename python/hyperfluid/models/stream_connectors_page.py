# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .stream_connector_response import StreamConnectorResponse


@dataclasses.dataclass(kw_only=True)
class StreamConnectorsPage(BaseModel):
    """One page of connectors and the total matching the same filters. A list carries no task
    traces: read the connector for them."""

    data: list[StreamConnectorResponse]

    limit: int

    page: int

    total: int
