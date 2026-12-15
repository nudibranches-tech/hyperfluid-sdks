# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UserInvite(BaseModel):
    """A user created by invitation: they get an email to verify their address
    and set a password."""

    email: str

    first_name: str | None | Unset = UNSET

    last_name: str | None | Unset = UNSET


class _UserInviteParamRequired(t.TypedDict):
    email: str


class UserInviteParam(_UserInviteParamRequired, total=False):
    """The JSON of :class:`UserInvite` as a dict, keyed by its JSON names: methods take either."""

    first_name: str | None

    last_name: str | None
