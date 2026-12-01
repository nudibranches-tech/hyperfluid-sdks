# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .request_payload import RequestPayload, RequestPayloadParam


@dataclasses.dataclass(kw_only=True)
class CreateAccessRequestBody(BaseModel):
    """The `CreateAccessRequestBody` object."""

    justification: str
    """Why the access is needed, 1 to 2000 characters. Shown to the approvers
    in the console; never copied into an email or the audit log."""

    payload: RequestPayload | RequestPayloadParam


class CreateAccessRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CreateAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    justification: str
    """Why the access is needed, 1 to 2000 characters. Shown to the approvers
    in the console; never copied into an email or the audit log."""

    payload: RequestPayload | RequestPayloadParam
