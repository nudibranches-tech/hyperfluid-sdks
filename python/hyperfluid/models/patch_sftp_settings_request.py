# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_exposure import SftpExposure, SftpExposureLiteral


@dataclasses.dataclass(kw_only=True)
class PatchSftpSettingsRequest(BaseModel):
    """The organization admin's SFTP choice. The exposure is required: the
    console never picks one on the caller's behalf."""

    exposure: SftpExposure | SftpExposureLiteral


class PatchSftpSettingsRequestParam(t.TypedDict):
    """The JSON of :class:`PatchSftpSettingsRequest` as a dict, keyed by its JSON names: methods take either."""

    exposure: SftpExposure | SftpExposureLiteral
