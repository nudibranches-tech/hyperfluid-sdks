# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaClientConnectionInfo(BaseModel):
    """The `KafkaClientConnectionInfo` object."""

    audience: str

    cluster_ca_available: bool

    granted_topics: list[str]
    """Topics the client may use: a prefixed grant ends with `*`, full access is `*`."""

    sasl_mechanism: str

    security_protocol: str

    bootstrap_servers: str | None = None
    """The in-cluster listener (`security_protocol`, `sasl_mechanism`)."""

    external_bootstrap_servers: str | None = None
    """The gateway listener, when the cluster has external access (TLS: `SASL_SSL` with the
    cluster CA, same SASL mechanism)."""

    token_endpoint: str | None = None
    """Absent while the client's credentials are not stored yet."""
