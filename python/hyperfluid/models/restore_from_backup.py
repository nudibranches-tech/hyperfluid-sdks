# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class RestoreFromBackup(BaseModel):
    """Optional restore descriptor: bootstrap the new database from an existing
    backup, or from a source database's continuous archive, instead of
    initializing it empty.

    Exactly one source must be named, because the two answer different
    questions:
    - `backup_id` — restore that one backup, as it was taken.
    - `source_instance_id` — restore that database's continuous archive. This is
      the route a `target_time` needs: CNPG selects the base backup itself from
      the target, so naming one alongside would be naming a backup CNPG may not
      use."""

    backup_id: UUID | None | Unset = UNSET
    """ID of the `ManagedPostgreSQLBackup` to restore. Must be `Completed` and
    live in the same harbor as the new database. Mutually exclusive with
    `source_instance_id`."""

    exclusive: bool | None | Unset = UNSET
    """Stop immediately *before* `target_time` rather than at it. Only
    meaningful with `target_time`."""

    source_instance_id: UUID | None | Unset = UNSET
    """ID of the database whose continuous archive to restore from. Must live
    in the same harbor as the new database. Mutually exclusive with
    `backup_id`."""

    target_time: datetime | None | Unset = UNSET
    """Point in time to recover to. Requires `source_instance_id`, and must
    fall inside the source's recovery window
    (`first_recoverability_point` .. now). When absent, recovery replays to
    the latest archived WAL."""


class RestoreFromBackupParam(t.TypedDict, total=False):
    """The JSON of :class:`RestoreFromBackup` as a dict, keyed by its JSON names: methods take either."""

    backup_id: UUID | None
    """ID of the `ManagedPostgreSQLBackup` to restore. Must be `Completed` and
    live in the same harbor as the new database. Mutually exclusive with
    `source_instance_id`."""

    exclusive: bool | None
    """Stop immediately *before* `target_time` rather than at it. Only
    meaningful with `target_time`."""

    source_instance_id: UUID | None
    """ID of the database whose continuous archive to restore from. Must live
    in the same harbor as the new database. Mutually exclusive with
    `backup_id`."""

    target_time: datetime | None
    """Point in time to recover to. Requires `source_instance_id`, and must
    fall inside the source's recovery window
    (`first_recoverability_point` .. now). When absent, recovery replays to
    the latest archived WAL."""
