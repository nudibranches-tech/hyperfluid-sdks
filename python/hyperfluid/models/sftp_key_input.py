# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SftpKeyInput(BaseModel):
    """Unknown fields are refused: a misspelt field must not be dropped silently."""

    public_key: str
    """One OpenSSH public key line, `ssh-ed25519` or `ecdsa-sha2-nistp256`."""

    label: str | None | Unset = UNSET
    """Shown in the list; the key's own comment when absent."""


class _SftpKeyInputParamRequired(t.TypedDict):
    public_key: str
    """One OpenSSH public key line, `ssh-ed25519` or `ecdsa-sha2-nistp256`."""


class SftpKeyInputParam(_SftpKeyInputParamRequired, total=False):
    """The JSON of :class:`SftpKeyInput` as a dict, keyed by its JSON names: methods take either."""

    label: str | None
    """Shown in the list; the key's own comment when absent."""
