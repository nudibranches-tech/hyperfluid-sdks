# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_reply import PermissionReply


@dataclasses.dataclass(kw_only=True)
class PermissionReplyRequest(BaseModel):
    """The `PermissionReplyRequest` object."""

    reply: PermissionReply

    message: str | None | Unset = UNSET
    """Optional human note forwarded to opencode (e.g. a reject reason)."""
