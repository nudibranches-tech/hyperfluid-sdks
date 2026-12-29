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

    client_id: str | None | Unset = UNSET
    """Client of the pool the email's "back to application" link returns to.
    Goes with `redirect_uri`: both or neither."""

    first_name: str | None | Unset = UNSET

    last_name: str | None | Unset = UNSET

    redirect_uri: str | None | Unset = UNSET
    """One of the redirect URIs registered on `client_id`, matched exactly."""

    send_invitation: bool | None = None
    """Email the invitation now. With `false` the account is only created and
    the invitation can be sent later with `POST /users/{user_id}/invitation`."""


class _UserInviteParamRequired(t.TypedDict):
    email: str


class UserInviteParam(_UserInviteParamRequired, total=False):
    """The JSON of :class:`UserInvite` as a dict, keyed by its JSON names: methods take either."""

    client_id: str | None
    """Client of the pool the email's "back to application" link returns to.
    Goes with `redirect_uri`: both or neither."""

    first_name: str | None

    last_name: str | None

    redirect_uri: str | None
    """One of the redirect URIs registered on `client_id`, matched exactly."""

    send_invitation: bool
    """Email the invitation now. With `false` the account is only created and
    the invitation can be sent later with `POST /users/{user_id}/invitation`."""
