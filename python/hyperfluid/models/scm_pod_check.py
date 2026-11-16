# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_pod_repo_check import ScmPodRepoCheck
    from .scm_pod_state import ScmPodState


@dataclasses.dataclass(kw_only=True)
class ScmPodCheck(BaseModel):
    """The `ScmPodCheck` object."""

    image_has_token_shim: bool
    """The image has the `gh`/`glab` shim that re-reads the token file."""

    repositories: list[ScmPodRepoCheck]

    state: ScmPodState

    token_current: bool | None = None
    """Whether the token in the pod is the stored one. `None` for a minted
    token, or when the pod could not say."""
