# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecretRefInput(BaseModel):
    """The `SecretRefInput` object."""

    env_var_name: str

    secret_name: str


class SecretRefInputParam(t.TypedDict):
    """The JSON of :class:`SecretRefInput` as a dict, keyed by its JSON names: methods take either."""

    env_var_name: str

    secret_name: str
