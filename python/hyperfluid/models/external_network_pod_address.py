# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ExternalNetworkPodAddress(BaseModel):
    """One address a pod of the app holds on the network."""

    address: str

    mac: str

    name: str
