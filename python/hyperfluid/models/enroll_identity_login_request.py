# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnrollIdentityLoginRequest(BaseModel):
    """Nothing to say: who enrols and under which name come from the token."""


class EnrollIdentityLoginRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`EnrollIdentityLoginRequest` as a dict, keyed by its JSON names: methods take either."""
