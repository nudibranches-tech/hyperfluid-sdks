# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .request_channel import RequestChannel, RequestChannelLiteral
    from .request_payload import RequestPayload, RequestPayloadParam


@dataclasses.dataclass(kw_only=True)
class CreateAccessRequestBody(BaseModel):
    """The `CreateAccessRequestBody` object."""

    justification: str
    """Why the access is needed, 1 to 2000 characters. Shown to the approvers
    in the console; never copied into an email or the audit log."""

    payload: RequestPayload | RequestPayloadParam

    channel: RequestChannel | RequestChannelLiteral | None | Unset = UNSET

    origin_path: str | None | Unset = UNSET
    """The console page the request was asked from, so the requester can be
    sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512
    characters, with no scheme, no host and no `..`. One leading `/` is
    dropped. Anything else is refused with 400."""


class _CreateAccessRequestBodyParamRequired(t.TypedDict):
    justification: str
    """Why the access is needed, 1 to 2000 characters. Shown to the approvers
    in the console; never copied into an email or the audit log."""

    payload: RequestPayload | RequestPayloadParam


class CreateAccessRequestBodyParam(_CreateAccessRequestBodyParamRequired, total=False):
    """The JSON of :class:`CreateAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    channel: RequestChannel | RequestChannelLiteral | None

    origin_path: str | None
    """The console page the request was asked from, so the requester can be
    sent back: a harbor-relative path of `[a-z0-9/_\\-.$]`, at most 512
    characters, with no scheme, no host and no `..`. One leading `/` is
    dropped. Anything else is refused with 400."""
