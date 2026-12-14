# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_ref import ChangeRef
    from .deployment_place import DeploymentPlace
    from .release_ref import ReleaseRef


@dataclasses.dataclass(kw_only=True)
class ArchDeployment(BaseModel):
    """Where the product runs now: a Change's Preview, Staging, Production."""

    place: DeploymentPlace

    ready: bool
    """A Preview still being deployed is not ready."""

    by: UUID | None = None

    change: ChangeRef | None = None

    digests: dict[str, str] | None = None
    """Staging and Production: the image digest of every part of the pinned release, by part."""

    image_digest: str | None = None
    """The entry part's image digest."""

    release: ReleaseRef | None = None

    since: datetime | None = None

    url: str | None = None

    volume_size: str | None = None
