# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_register_item import AccessRequestRegisterItem


@dataclasses.dataclass(kw_only=True)
class AccessRequestRegisterPage(BaseModel):
    """One page of the register, newest first."""

    items: list[AccessRequestRegisterItem]

    next_cursor: str | None = None
    """Pass it as `cursor` for the next page; absent on the last."""
