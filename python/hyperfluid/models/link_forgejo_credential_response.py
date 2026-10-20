# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LinkForgejoCredentialResponse(BaseModel):
    """The `LinkForgejoCredentialResponse` object."""

    credential: str
    """Name of the Git Credential secret that holds the token."""

    replaced: bool
    """An existing secret of that name was given the new token."""

    username: str
    """Forgejo login the token acts as: the caller's own."""
