# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .identity_provider import IdentityProvider


@dataclasses.dataclass(kw_only=True)
class IdentityProviderList(BaseModel):
    """The organization's brokers, and whether it may change them."""

    providers: list[IdentityProvider]

    sign_in_enforced_by_platform: bool
    """A platform provider owns this organization's sign-in exclusively: its
    own brokers cannot be created, edited or enabled until it lets go."""
