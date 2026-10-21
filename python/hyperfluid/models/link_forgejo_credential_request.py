# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class LinkForgejoCredentialRequest(BaseModel):
    """The `LinkForgejoCredentialRequest` object."""

    name: str | None | Unset = UNSET
    """Name of the Git Credential secret to keep the token in. Absent:
    `<environment>/git/forgejo-<your Forgejo login>`. An existing Git
    Credential of that name gets the new token."""
