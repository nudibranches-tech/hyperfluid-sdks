# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class VolumeBackupInput(BaseModel):
    """Whether the volumes of an app or a workstation are backed up. At creation, omitting it
    creates the resource without backups (with them while the `volume_backups_required` rule is
    on); on an edit, omitting it leaves the choice unchanged."""

    enabled: bool
    """`true` backs the volumes up. `false` is refused while the organization's
    `volume_backups_required` security rule is on."""

    backup_target_id: UUID | None | Unset = UNSET
    """A backup target of the same environment the points go to: ready, the organization's own
    (not the environment's default or the platform's), with TLS verified, and on port 443 or
    80 for an explicit endpoint. Omitted: the platform's placement. The whole choice is
    replaced on an edit, so omitting it there moves the points back to the platform."""


class _VolumeBackupInputParamRequired(t.TypedDict):
    enabled: bool
    """`true` backs the volumes up. `false` is refused while the organization's
    `volume_backups_required` security rule is on."""


class VolumeBackupInputParam(_VolumeBackupInputParamRequired, total=False):
    """The JSON of :class:`VolumeBackupInput` as a dict, keyed by its JSON names: methods take either."""

    backup_target_id: UUID | None
    """A backup target of the same environment the points go to: ready, the organization's own
    (not the environment's default or the platform's), with TLS verified, and on port 443 or
    80 for an explicit endpoint. Omitted: the platform's placement. The whole choice is
    replaced on an edit, so omitting it there moves the points back to the platform."""
