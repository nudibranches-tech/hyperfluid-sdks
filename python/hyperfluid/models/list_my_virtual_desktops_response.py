# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_desktop_response import VirtualDesktopResponse


@dataclasses.dataclass(kw_only=True)
class ListMyVirtualDesktopsResponse(BaseModel):
    """The `ListMyVirtualDesktopsResponse` object."""

    items: list[VirtualDesktopResponse]
