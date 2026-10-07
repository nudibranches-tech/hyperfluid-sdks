# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TestOciLoginRequestBody(BaseModel):
    """The `TestOciLoginRequestBody` object."""

    password: str

    registry_url: str
    """Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`."""

    username: str
