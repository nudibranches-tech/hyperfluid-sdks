# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BucketCredentials(BaseModel):
    """The `BucketCredentials` object."""

    access_key: str

    endpoint: str

    secret_key: str
