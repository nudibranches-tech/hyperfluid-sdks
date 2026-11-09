# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VerifySignupRequestBody(BaseModel):
    """The `VerifySignupRequestBody` object."""

    code: str


class VerifySignupRequestBodyParam(t.TypedDict):
    """The JSON of :class:`VerifySignupRequestBody` as a dict, keyed by its JSON names: methods take either."""

    code: str
