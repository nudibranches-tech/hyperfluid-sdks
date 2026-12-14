# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TokenLifetimesSpec(BaseModel):
    """The `TokenLifetimesSpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "access_token_seconds": "accessTokenSeconds",
        "session_idle_seconds": "sessionIdleSeconds",
        "session_max_seconds": "sessionMaxSeconds",
    }

    access_token_seconds: int | None = None

    session_idle_seconds: int | None = None
    """A session ends after this much inactivity."""

    session_max_seconds: int | None = None
    """A session ends after this long, active or not."""


class TokenLifetimesSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`TokenLifetimesSpec` as a dict, keyed by its JSON names: methods take either."""

    accessTokenSeconds: int | None

    sessionIdleSeconds: int | None
    """A session ends after this much inactivity."""

    sessionMaxSeconds: int | None
    """A session ends after this long, active or not."""
