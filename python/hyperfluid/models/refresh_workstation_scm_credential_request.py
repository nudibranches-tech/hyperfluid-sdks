# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshWorkstationScmCredentialRequest(BaseModel):
    """The `RefreshWorkstationScmCredentialRequest` object."""

    remint: bool | None = None
    """Mint a new Forgejo token instead of re-applying the stored one. Minted
    credentials only; the previous token stays valid (#3603)."""


class RefreshWorkstationScmCredentialRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`RefreshWorkstationScmCredentialRequest` as a dict, keyed by its JSON names: methods take either."""

    remint: bool
    """Mint a new Forgejo token instead of re-applying the stored one. Minted
    credentials only; the previous token stays valid (#3603)."""
