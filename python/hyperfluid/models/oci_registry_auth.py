# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OciRegistryAuth(BaseModel):
    """The `OciRegistryAuth` object."""

    auth: str

    password: str

    username: str
