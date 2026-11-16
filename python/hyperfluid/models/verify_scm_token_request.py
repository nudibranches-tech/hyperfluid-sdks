# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VerifyScmTokenRequest(BaseModel):
    """The candidate token of the `verify` preflight. Write-only: never logged,
    never echoed."""

    token: str


class VerifyScmTokenRequestParam(t.TypedDict):
    """The JSON of :class:`VerifyScmTokenRequest` as a dict, keyed by its JSON names: methods take either."""

    token: str
