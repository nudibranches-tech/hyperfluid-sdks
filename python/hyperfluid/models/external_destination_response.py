# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .external_destination_port_response import ExternalDestinationPortResponse


@dataclasses.dataclass(kw_only=True)
class ExternalDestinationResponse(BaseModel):
    """One destination of a network an app may be allowed to reach."""

    cidr: str

    description: str

    name: str

    ports: list[ExternalDestinationPortResponse]
