# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegisterInvitationRequest(BaseModel):
    """The `RegisterInvitationRequest` object."""

    first_name: str

    last_name: str

    password: str


class RegisterInvitationRequestParam(t.TypedDict):
    """The JSON of :class:`RegisterInvitationRequest` as a dict, keyed by its JSON names: methods take either."""

    first_name: str

    last_name: str

    password: str
