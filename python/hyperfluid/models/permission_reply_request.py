# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_reply import PermissionReply, PermissionReplyLiteral


@dataclasses.dataclass(kw_only=True)
class PermissionReplyRequest(BaseModel):
    """The `PermissionReplyRequest` object."""

    reply: PermissionReply | PermissionReplyLiteral

    message: str | None | Unset = UNSET
    """Optional human note forwarded to opencode (e.g. a reject reason)."""


class _PermissionReplyRequestParamRequired(t.TypedDict):
    reply: PermissionReply | PermissionReplyLiteral


class PermissionReplyRequestParam(_PermissionReplyRequestParamRequired, total=False):
    """The JSON of :class:`PermissionReplyRequest` as a dict, keyed by its JSON names: methods take either."""

    message: str | None
    """Optional human note forwarded to opencode (e.g. a reject reason)."""
