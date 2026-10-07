# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomDomainResponse(BaseModel):
    """Combined spec + status for one `customDomains[]` entry, returned to the UI."""

    fqdn: str

    tls_mode: str
    """`"acme"` or `"secret"`."""

    certificate_secret_name: str | None = None
    """Live TLS Secret backing the route (either user-provided or cert-manager-issued)."""

    message: str | None = None
    """Operator-supplied explanation for every non-`ready` state."""

    observed_addresses: list[str] | None = None
    """Addresses this FQDN currently resolves to, as last observed by the operator.
    Populated when the entry is stuck in `pendingDns`."""

    state: str | None = None
    """Per-domain lifecycle from `status.customDomains[]`. One of
    `pendingVerification`, `conflict`, `pendingDns`, `provisioning`, `ready`,
    `error`. `None` until the operator has reconciled this entry."""

    target: str | None = None
    """IPv4 address the user must point this FQDN at with an `A` record."""

    tls_secret_name: str | None = None
    """User-provided TLS Secret name when `tls_mode == "secret"`."""
