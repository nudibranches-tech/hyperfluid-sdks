# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .sftp_access import SftpAccess, SftpAccessLiteral
    from .sftp_key_input import SftpKeyInput, SftpKeyInputParam


@dataclasses.dataclass(kw_only=True)
class CreateSftpAccountRequest(BaseModel):
    """Unknown fields are refused: a misspelt `allowed_source_cidrs` would
    otherwise create an unrestricted account."""

    access: SftpAccess | SftpAccessLiteral

    authorized_keys: t.Sequence[SftpKeyInput | SftpKeyInputParam]
    """At least one."""

    bucket: str
    """An existing bucket of this environment."""

    login: str
    """`^[a-z0-9][a-z0-9._-]{0,63}$`, unique in the organization, immutable."""

    allowed_source_cidrs: list[str] | None | Unset = UNSET
    """Absent: no restriction. `[]`: no source allowed."""

    prefix: str | None = None
    """Empty (the whole bucket), or canonical and `/`-terminated."""


class _CreateSftpAccountRequestParamRequired(t.TypedDict):
    access: SftpAccess | SftpAccessLiteral

    authorized_keys: t.Sequence[SftpKeyInput | SftpKeyInputParam]
    """At least one."""

    bucket: str
    """An existing bucket of this environment."""

    login: str
    """`^[a-z0-9][a-z0-9._-]{0,63}$`, unique in the organization, immutable."""


class CreateSftpAccountRequestParam(
    _CreateSftpAccountRequestParamRequired, total=False
):
    """The JSON of :class:`CreateSftpAccountRequest` as a dict, keyed by its JSON names: methods take either."""

    allowed_source_cidrs: list[str] | None
    """Absent: no restriction. `[]`: no source allowed."""

    prefix: str
    """Empty (the whole bucket), or canonical and `/`-terminated."""
