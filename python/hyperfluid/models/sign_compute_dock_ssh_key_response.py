# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignComputeDockSshKeyResponse(BaseModel):
    """The `SignComputeDockSshKeyResponse` object."""

    certificate: str
    """The signed OpenSSH user certificate (`ssh-...-cert-v01@openssh.com ...`),
    to be written next to the caller's private key as `*-cert.pub`."""

    principal: str
    """The single principal the certificate is valid for — derived from the
    authenticated caller, never from the request."""

    ttl_seconds: int
    """Certificate lifetime in seconds (3h). The certificate cannot be renewed."""
