# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .registry_proxy_image_response import RegistryProxyImageResponse


@dataclasses.dataclass(kw_only=True)
class RegistryProxyImagesResponse(BaseModel):
    """The `RegistryProxyImagesResponse` object."""

    images: list[RegistryProxyImageResponse]
