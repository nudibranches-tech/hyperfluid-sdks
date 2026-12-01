# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_response import AccessRequestResponse


@dataclasses.dataclass(kw_only=True)
class AccessRequestListResponse(BaseModel):
    """The `AccessRequestListResponse` object."""

    items: list[AccessRequestResponse]

    total: int
