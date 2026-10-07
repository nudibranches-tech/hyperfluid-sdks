# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_check_item import AccessCheckItem


@dataclasses.dataclass(kw_only=True)
class AccessCheckRequestBody(BaseModel):
    """The `AccessCheckRequestBody` object."""

    checks: list[AccessCheckItem]
