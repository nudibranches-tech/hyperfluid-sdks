# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuthProvider(BaseModel):
    """Identity provider of a container app's sign-in."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "user_pool": "userPool",
    }

    user_pool: str
    """A `UserPool` of the app's harbor, by name."""


class AuthProviderParam(t.TypedDict):
    """The JSON of :class:`AuthProvider` as a dict, keyed by its JSON names: methods take either."""

    userPool: str
    """A `UserPool` of the app's harbor, by name."""
