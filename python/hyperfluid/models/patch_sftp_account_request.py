# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .sftp_access import SftpAccess, SftpAccessLiteral


@dataclasses.dataclass(kw_only=True)
class PatchSftpAccountRequest(BaseModel):
    """Unknown fields are refused, the immutable `login` included: a change the
    account cannot take is never answered 200 as if it had been made."""

    access: SftpAccess | SftpAccessLiteral | None | Unset = UNSET

    allowed_source_cidrs: list[str] | None | Unset = UNSET
    """Absent leaves the restriction alone; `null` lifts it; `[]` allows no
    source."""

    bucket: str | None | Unset = UNSET

    prefix: str | None | Unset = UNSET


class PatchSftpAccountRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchSftpAccountRequest` as a dict, keyed by its JSON names: methods take either."""

    access: SftpAccess | SftpAccessLiteral | None

    allowed_source_cidrs: list[str] | None
    """Absent leaves the restriction alone; `null` lifts it; `[]` allows no
    source."""

    bucket: str | None

    prefix: str | None
