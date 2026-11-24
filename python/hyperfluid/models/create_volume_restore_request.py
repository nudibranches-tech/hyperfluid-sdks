# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .volume_backup_source_kind import (
        VolumeBackupSourceKind,
        VolumeBackupSourceKindLiteral,
    )
    from .volume_restore_mode import VolumeRestoreMode, VolumeRestoreModeLiteral


@dataclasses.dataclass(kw_only=True)
class CreateVolumeRestoreRequest(BaseModel):
    """`POST /volume-restores`."""

    backup_name: str
    """The restore point to bring back."""

    consumer_kind: VolumeBackupSourceKind | VolumeBackupSourceKindLiteral

    consumer_name: str
    """The app or workstation. `InPlace`: the app the point was taken from."""

    mode: VolumeRestoreMode | VolumeRestoreModeLiteral

    align_database: bool | None = None
    """The platform forge only, `InPlace`: its database comes back to the point's time with the
    volume. The forge is stopped by the restore and started again after it."""

    safety_backup: bool | None | Unset = UNSET
    """`InPlace` only: `false` skips the point taken before the volume is replaced. Omitted,
    it is taken."""

    volume_name: str | None | Unset = UNSET
    """An app's `NewClaim`: the name of the new persistence entry, whose volume is
    `<app>-<volume_name>`. Ignored otherwise."""


class _CreateVolumeRestoreRequestParamRequired(t.TypedDict):
    backup_name: str
    """The restore point to bring back."""

    consumer_kind: VolumeBackupSourceKind | VolumeBackupSourceKindLiteral

    consumer_name: str
    """The app or workstation. `InPlace`: the app the point was taken from."""

    mode: VolumeRestoreMode | VolumeRestoreModeLiteral


class CreateVolumeRestoreRequestParam(
    _CreateVolumeRestoreRequestParamRequired, total=False
):
    """The JSON of :class:`CreateVolumeRestoreRequest` as a dict, keyed by its JSON names: methods take either."""

    align_database: bool
    """The platform forge only, `InPlace`: its database comes back to the point's time with the
    volume. The forge is stopped by the restore and started again after it."""

    safety_backup: bool | None
    """`InPlace` only: `false` skips the point taken before the volume is replaced. Omitted,
    it is taken."""

    volume_name: str | None
    """An app's `NewClaim`: the name of the new persistence entry, whose volume is
    `<app>-<volume_name>`. Ignored otherwise."""
