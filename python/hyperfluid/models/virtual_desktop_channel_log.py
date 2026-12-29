# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopChannelLog(BaseModel):
    """Audit payload for one channel fact of a Bluewarp session, copied from the host's event log by the console's poller. The actor
    is the session's owner. Never content: the host does not send any."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "bytes_": "bytes",
    }

    harbor_id: UUID

    host_time: datetime
    """The host's clock when it recorded the fact."""

    kind: str
    """The host's event kind."""

    resource_id: str
    """`<harbor slug>/<virtual machine id>`, so the audit-log API's
    `resource_id` filter reaches the desktop's channel facts."""

    session_id: UUID

    virtual_machine_id: UUID

    bytes_: int | None = None
    """Bytes transferred (clipboard, file)."""

    bytes_read: int | None = None

    bytes_written: int | None = None

    dir: str | None = None
    """`to_host` or `from_host` (transfers, sound; the microphone is
    `audio.start` / `audio.stop` with `to_host`)."""

    directories: int | None = None
    """How many directories they are in, when more than one."""

    directory: str | None = None
    """A directory, relative to the shared folder: a `drive.io` that sums
    several files closed in or under it (same bounds as `name`)."""

    event_id: UUID | None = None
    """UUIDv5 of the fact's place in the host's log (VM uid, host boot,
    `seq`): the same fact read twice (a retried poll, a console that
    stopped before it saved its cursor) carries the same id, which the
    audit pipeline publishes as the record id."""

    family: str | None = None
    """The channel family a `channel.violation` names (`clipboard`, `file`,
    `audio`, `drive`…)."""

    files: int | None = None
    """How many files such a `drive.io` sums, exactly."""

    name: str | None = None
    """A transferred file's name, or a shared folder's name (at most 512
    bytes; control, bidi and invisible characters removed)."""

    names: list[str] | None = None
    """The names of the files in `directory`: at most 64, 2 KiB together, each
    cleaned like `name`."""

    names_omitted: int | None = None
    """How many files of `directory` are not in `names`, when some are not."""

    path: str | None = None
    """The path of one file, relative to the shared folder (`drive.io` of a
    single file; same bounds). Never a directory: see `directory`."""

    read_only: bool | None = None
    """The shared folder is mounted read-only."""

    result: str | None = None
    """The outcome of a transfer (`stored`, `complete`, `refused:too_large`…),
    or what a `channel.violation` broke."""

    sha256: str | None = None
    """Lowercase hex SHA-256 of what was transferred (clipboard, file
    transfer). The host computes none for the shared folder (`drive.io`)."""
