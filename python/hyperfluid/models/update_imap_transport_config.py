# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef


@dataclasses.dataclass(kw_only=True)
class UpdateImapTransportConfig(BaseModel):
    """[`ImapTransportConfig`] for an edit: leaving both `password` and
    `password_secret` unset keeps the mailbox password the connector has."""

    folder: str

    host: str

    port: int

    username: str

    ca_cert: str | None = None

    catch_all: bool | None = None

    password: str | None = None
    """A new password, as a literal. Omit both password fields to keep the
    current one."""

    password_secret: SecretRef | None = None

    use_tls: bool | None = None
