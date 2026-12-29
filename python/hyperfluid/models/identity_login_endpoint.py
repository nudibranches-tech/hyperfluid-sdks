# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .identity_login_endpoint_kind import IdentityLoginEndpointKind


@dataclasses.dataclass(kw_only=True)
class IdentityLoginEndpoint(BaseModel):
    """One address of the database's primary. Poolers are never listed: they
    cannot carry this sign-in."""

    host: str

    kind: IdentityLoginEndpointKind

    port: int

    tls_server_name: str
    """The name the server's certificate carries: what `sslmode=verify-full`
    must check whatever address is dialled."""
