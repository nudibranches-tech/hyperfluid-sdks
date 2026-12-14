# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .deployment_place import DeploymentPlace
    from .release_ref import ReleaseRef


@dataclasses.dataclass(kw_only=True)
class DesignSourceOption(BaseModel):
    """One entry of the version bar: a release with where it runs, or the head of `main`."""

    places: list[DeploymentPlace]

    version: int

    release: ReleaseRef | None = None
