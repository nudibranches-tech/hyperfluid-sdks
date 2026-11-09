# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class LinkForgejoCredentialRequest(BaseModel):
    """The `LinkForgejoCredentialRequest` object."""

    name: str | None | Unset = UNSET
    """Name of the Git Credential secret to keep the token in. Absent:
    `<environment>/git/forgejo-<your Forgejo login>`. An existing Git
    Credential of that name gets the new token."""


class LinkForgejoCredentialRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`LinkForgejoCredentialRequest` as a dict, keyed by its JSON names: methods take either."""

    name: str | None
    """Name of the Git Credential secret to keep the token in. Absent:
    `<environment>/git/forgejo-<your Forgejo login>`. An existing Git
    Credential of that name gets the new token."""
