# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TestOciLoginRequestBody(BaseModel):
    """The `TestOciLoginRequestBody` object."""

    password: str

    registry_url: str
    """Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`."""

    username: str


class TestOciLoginRequestBodyParam(t.TypedDict):
    """The JSON of :class:`TestOciLoginRequestBody` as a dict, keyed by its JSON names: methods take either."""

    password: str

    registry_url: str
    """Registry URL, e.g. `https://ghcr.io` or `registry.example.com:5000`."""

    username: str
