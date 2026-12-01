# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_access_setting import SftpAccessSetting


@dataclasses.dataclass(kw_only=True)
class SftpAccessChange(BaseModel):
    """An account's access, before and after a change."""

    current: SftpAccessSetting

    previous: SftpAccessSetting
