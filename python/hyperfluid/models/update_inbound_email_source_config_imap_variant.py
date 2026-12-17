# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class UpdateInboundEmailSourceConfigImapVariant(BaseModel):
    """The `UpdateInboundEmailSourceConfigImapVariant` object."""

    folder: str

    host: str

    port: int

    username: str

    transport: t.Literal["imap"] = "imap"

    ca_cert: str | None = None

    catch_all: bool | None = None

    password: str | None = None
    """A new password, as a literal. Omit both password fields to keep the
    current one."""

    password_secret: SecretRef | None = None

    use_tls: bool | None = None


class _UpdateInboundEmailSourceConfigImapVariantParamRequired(t.TypedDict):
    folder: str

    host: str

    port: int

    username: str

    transport: t.Literal["imap"]


class UpdateInboundEmailSourceConfigImapVariantParam(
    _UpdateInboundEmailSourceConfigImapVariantParamRequired, total=False
):
    """The JSON of :class:`UpdateInboundEmailSourceConfigImapVariant` as a dict, keyed by its JSON names: methods take either."""

    ca_cert: str | None

    catch_all: bool

    password: str | None
    """A new password, as a literal. Omit both password fields to keep the
    current one."""

    password_secret: SecretRef | SecretRefParam | None

    use_tls: bool
