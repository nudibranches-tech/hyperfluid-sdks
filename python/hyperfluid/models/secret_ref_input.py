# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecretRefInput(BaseModel):
    """The `SecretRefInput` object."""

    env_var_name: str

    secret_name: str
