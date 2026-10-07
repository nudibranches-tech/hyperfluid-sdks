# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_isolation_view import NetworkIsolationView


@dataclasses.dataclass(kw_only=True)
class HarborNetworkIsolationResponse(BaseModel):
    """The `HarborNetworkIsolationResponse` object."""

    network_isolation: NetworkIsolationView
