# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlUserCrdSpecResponse(BaseModel):
    """The `ManagedPostgresqlUserCrdSpecResponse` object."""

    cluster_name: str

    permission_level: str

    username: str
