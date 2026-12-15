# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .deployment_place import DeploymentPlace
    from .design_build import DesignBuild
    from .release_ref import ReleaseRef


@dataclasses.dataclass(kw_only=True)
class DesignSource(BaseModel):
    """What the Design tab reads: a Release (and where it runs) or a Spec version, the commit its Spec
    is read at, and the Build its renders come from. "Build b-6555fc3 · Release 2 · Production"."""

    commit_sha: str

    places: list[DeploymentPlace]
    """Where that release runs now."""

    version: int
    """The Spec version the Screens are read at."""

    build: DesignBuild | None = None

    release: ReleaseRef | None = None
