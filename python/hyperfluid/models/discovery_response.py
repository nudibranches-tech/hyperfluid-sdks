# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DiscoveryResponse(BaseModel):
    """The `DiscoveryResponse` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "providers_v1": "providers.v1",
    }

    providers_v1: str
