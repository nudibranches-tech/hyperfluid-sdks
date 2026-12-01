# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .network_protocol import NetworkProtocol


@dataclasses.dataclass(kw_only=True)
class LinkPort(BaseModel):
    """The `LinkPort` object."""

    port: int

    protocol: NetworkProtocol
