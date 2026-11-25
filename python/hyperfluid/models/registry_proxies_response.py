# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .registry_proxy_response import RegistryProxyResponse


@dataclasses.dataclass(kw_only=True)
class RegistryProxiesResponse(BaseModel):
    """The `RegistryProxiesResponse` object."""

    proxies: list[RegistryProxyResponse]
