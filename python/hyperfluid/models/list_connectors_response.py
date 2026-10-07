# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .connector_descriptor_response import ConnectorDescriptorResponse


@dataclasses.dataclass(kw_only=True)
class ListConnectorsResponse(BaseModel):
    """The `ListConnectorsResponse` object."""

    connectors: list[ConnectorDescriptorResponse]
