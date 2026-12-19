# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_destination_response import ExternalDestinationResponse


@dataclasses.dataclass(kw_only=True)
class ExternalNetworkResponse(BaseModel):
    """An external network the environment may attach apps to."""

    destinations: list[ExternalDestinationResponse]

    name: str
    """The network id: what `network.external_networks[].network` names."""

    ready: bool
    """Whether the platform declared the network usable now."""

    subnet: str
    """The VLAN's IPv4 subnet."""

    description: str | None = None

    display_name: str | None = None
