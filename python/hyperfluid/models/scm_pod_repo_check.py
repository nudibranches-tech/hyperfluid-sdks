# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_pod_state import ScmPodState


@dataclasses.dataclass(kw_only=True)
class ScmPodRepoCheck(BaseModel):
    """The `ScmPodRepoCheck` object."""

    dir: str

    state: ScmPodState
