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
    """The mailbox password, as a literal.

    Optional since #4237: a caller whose password already lives in the
    secret manager sends `password_secret_id` instead, and exactly one of the
    two is required. Nothing is persisted either way — this endpoint opens a
    session and closes it — but the literal form means the password travels
    in a request body, and a console that only ever holds a secret id can now
    avoid that."""

    password_secret_id: UUID | None | Unset = UNSET
    """A `plaintext` Passe-Partout secret in **this** organization holding the
    password.

    Deliberately a bare id and not a `{organization_id, secret_id}` pair: the
    organization is the route's, so this endpoint cannot express a read
    outside the caller's own tenant. The secret is still put through the
    admission gate ([`SecretUsage::PipelineImapProbePassword`]), so one member
    cannot dereference another's private secret by probing a mail server
    with it."""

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
    """The mailbox password, as a literal.

    Optional since #4237: a caller whose password already lives in the
    secret manager sends `password_secret_id` instead, and exactly one of the
    two is required. Nothing is persisted either way — this endpoint opens a
    session and closes it — but the literal form means the password travels
    in a request body, and a console that only ever holds a secret id can now
    avoid that."""

    password_secret_id: UUID | None
    """A `plaintext` Passe-Partout secret in **this** organization holding the
    password.

    Deliberately a bare id and not a `{organization_id, secret_id}` pair: the
    organization is the route's, so this endpoint cannot express a read
    outside the caller's own tenant. The secret is still put through the
    admission gate ([`SecretUsage::PipelineImapProbePassword`]), so one member
    cannot dereference another's private secret by probing a mail server
    with it."""

    use_tls: bool
