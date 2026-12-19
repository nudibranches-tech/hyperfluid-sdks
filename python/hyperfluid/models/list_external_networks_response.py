# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_network_response import ExternalNetworkResponse


@dataclasses.dataclass(kw_only=True)
class ListExternalNetworksResponse(BaseModel):
    """The `ListExternalNetworksResponse` object."""

    external_networks: list[ExternalNetworkResponse]
