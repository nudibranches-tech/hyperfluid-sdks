# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignComputeDockSshKeyRequest(BaseModel):
    """The `SignComputeDockSshKeyRequest` object."""

    public_key: str
    """The caller's SSH **public** key in OpenSSH authorized-keys format
    (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key."""


class SignComputeDockSshKeyRequestParam(t.TypedDict):
    """The JSON of :class:`SignComputeDockSshKeyRequest` as a dict, keyed by its JSON names: methods take either."""

    public_key: str
    """The caller's SSH **public** key in OpenSSH authorized-keys format
    (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key."""
