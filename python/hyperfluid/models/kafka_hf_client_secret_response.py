# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaHfClientSecretResponse(BaseModel):
    """The credentials of a client, shown once per secret version. Sent with
    `Cache-Control: no-store`; never logged or audited."""

    audience: str

    client_secret: str

    keycloak_client_id: str

    token_endpoint: str

    bootstrap_servers: str | None = None

    external_bootstrap_servers: str | None = None
