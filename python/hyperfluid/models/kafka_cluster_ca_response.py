# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaClusterCaResponse(BaseModel):
    """The `KafkaClusterCaResponse` object."""

    pem: str
    """The cluster CA certificate, PEM. Clients pin it to verify the brokers."""
