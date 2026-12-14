# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .persistence import Persistence


@dataclasses.dataclass(kw_only=True)
class Runtime(BaseModel):
    """What a release runs, copied into the release when it is built."""

    args: list[str]

    command: list[str]

    health_path: str
    """The health check path; empty for a `job` part."""

    image_repository: str

    image_tag: str

    port: int
    """The port the part listens on; 0 for a `job` part, which listens on none."""

    image_digest: str | None = None
    """The manifest digest the image is pinned by (`sha256:…`), read from the registry by the
    Build: the app runs `repository:tag@digest`, so a moved tag never changes what runs."""

    persistence: Persistence | None = None

    schedule: str | None = None
    """When a `job` part runs (its cron schedule): the app is a CronJob. Absent for a part that
    serves, so the runtime of a `web`/`service` part (and every release hash before job parts)
    stays byte-identical."""
