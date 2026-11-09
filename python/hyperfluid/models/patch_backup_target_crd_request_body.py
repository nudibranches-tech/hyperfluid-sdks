# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchBackupTargetCrdRequestBody(BaseModel):
    """The `PatchBackupTargetCrdRequestBody` object."""

    access_key_secret_name: str | None | Unset = UNSET

    description: str | None | Unset = UNSET

    destination_path: str | None | Unset = UNSET

    endpoint_url: str | None | Unset = UNSET

    retention_days: int | None | Unset = UNSET
    """Days of backups and WAL archives to keep before expiring them, 1..=35."""

    secret_access_key_secret_name: str | None | Unset = UNSET

    tags: list[str] | None | Unset = UNSET


class PatchBackupTargetCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchBackupTargetCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    access_key_secret_name: str | None

    description: str | None

    destination_path: str | None

    endpoint_url: str | None

    retention_days: int | None
    """Days of backups and WAL archives to keep before expiring them, 1..=35."""

    secret_access_key_secret_name: str | None

    tags: list[str] | None
