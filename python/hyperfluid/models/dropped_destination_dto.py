# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DroppedDestinationDto(BaseModel):
    """The `DroppedDestinationDto` object."""

    count: int

    destination: str

    kind: str
    """`fqdn` | `cidr`."""

    last_seen: str

    port: int | None = None

    protocol: str | None = None

    resource_kind: str | None = None

    resource_name: str | None = None
