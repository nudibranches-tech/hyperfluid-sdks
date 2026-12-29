# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class TestImapConnectionRequest(BaseModel):
    """The `TestImapConnectionRequest` object."""

    folder: str

    host: str

    port: int

    username: str

    ca_cert: str | None | Unset = UNSET

    password: str | None | Unset = UNSET
    """The mailbox password, as a literal."""

    password_secret_id: UUID | None | Unset = UNSET
    """A `plaintext` Passe-Partout secret in **this** organization holding the
    password."""

    use_tls: bool | None = None


class _TestImapConnectionRequestParamRequired(t.TypedDict):
    folder: str

    host: str

    port: int

    username: str


class TestImapConnectionRequestParam(
    _TestImapConnectionRequestParamRequired, total=False
):
    """The JSON of :class:`TestImapConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    ca_cert: str | None

    password: str | None
    """The mailbox password, as a literal."""

    password_secret_id: UUID | None
    """A `plaintext` Passe-Partout secret in **this** organization holding the
    password."""

    use_tls: bool
