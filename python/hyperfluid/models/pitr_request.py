# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PitrRequest(BaseModel):
    """Opt in to point-in-time recovery, and choose how tight it is.

    PostgreSQL ships its write-ahead log to object storage one 16 MiB segment at
    a time, and a segment is archived only when it fills or when a timer forces
    a switch. The interval is therefore the worst-case recovery point objective
    for an *idle* database — a busy one fills segments and ships faster on its
    own."""

    enabled: bool
    """Keep a bounded recovery point objective.

    `false` does not stop WAL archiving — nothing can, while a backup target
    is attached, because a base backup is not consistent without it. It
    drops the forced segment switch, so WAL ships only when a segment fills:
    the database stays restorable to its backups and to whatever WAL
    happened to fill, but an idle hour may not be recoverable. That trades
    a guarantee for the 16 MiB PUT a forced switch costs every interval."""

    archive_interval_seconds: int | None | Unset = UNSET
    """Seconds between forced WAL segment switches. Absent takes the platform's
    recommended interval, resolved when the cluster is reconciled rather
    than frozen into the resource now.

    On a PATCH the three states differ: absent keeps whatever interval the
    database already pins, `null` clears that pin back to the platform's
    recommended interval (the resource then carries no interval at all),
    and a number pins it. On create, `null` and absent are the same thing.

    Five minutes is the recommended floor, not the enforced one: a shorter
    interval is a legitimate choice for a database whose writes are worth
    more than the segments. One minute is the hard floor, because below it
    the cost of near-empty segments lands on the shared object store rather
    than on the database that chose it."""


class _PitrRequestParamRequired(t.TypedDict):
    enabled: bool
    """Keep a bounded recovery point objective.

    `false` does not stop WAL archiving — nothing can, while a backup target
    is attached, because a base backup is not consistent without it. It
    drops the forced segment switch, so WAL ships only when a segment fills:
    the database stays restorable to its backups and to whatever WAL
    happened to fill, but an idle hour may not be recoverable. That trades
    a guarantee for the 16 MiB PUT a forced switch costs every interval."""


class PitrRequestParam(_PitrRequestParamRequired, total=False):
    """The JSON of :class:`PitrRequest` as a dict, keyed by its JSON names: methods take either."""

    archive_interval_seconds: int | None
    """Seconds between forced WAL segment switches. Absent takes the platform's
    recommended interval, resolved when the cluster is reconciled rather
    than frozen into the resource now.

    On a PATCH the three states differ: absent keeps whatever interval the
    database already pins, `null` clears that pin back to the platform's
    recommended interval (the resource then carries no interval at all),
    and a number pins it. On create, `null` and absent are the same thing.

    Five minutes is the recommended floor, not the enforced one: a shorter
    interval is a legitimate choice for a database whose writes are worth
    more than the segments. One minute is the hard floor, because below it
    the cost of near-empty segments lands on the shared object store rather
    than on the database that chose it."""
