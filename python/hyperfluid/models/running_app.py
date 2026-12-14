# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .running_volume import RunningVolume


@dataclasses.dataclass(kw_only=True)
class RunningApp(BaseModel):
    """What runs in an environment, read from its app (never from the release it should run)."""

    image_repository: str

    image_tag: str

    public: bool
    """The app is reachable from the internet."""

    ready_replicas: int
    """The replicas that run its current spec and are ready."""

    replicas: int
    """The replicas the app asks for."""

    volumes: list[RunningVolume]

    endpoint: str | None = None
    """The platform URL of the app."""

    health_path: str | None = None

    image_digest: str | None = None

    port: int | None = None
    """The primary port (`http`), else the first."""

    ready_changed_at: datetime | None = None
    """When the app last became ready or stopped being ready, as its status records it; absent
    when it records none."""
