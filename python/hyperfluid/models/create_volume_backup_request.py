# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateVolumeBackupRequest(BaseModel):
    """`POST /volume-backups`."""

    claim_name: str
    """The volume to back up now."""


class CreateVolumeBackupRequestParam(t.TypedDict):
    """The JSON of :class:`CreateVolumeBackupRequest` as a dict, keyed by its JSON names: methods take either."""

    claim_name: str
    """The volume to back up now."""
