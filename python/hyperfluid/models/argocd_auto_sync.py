# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_auto_sync_state import ArgocdAutoSyncState
    from .argocd_pause_info import ArgocdPauseInfo


@dataclasses.dataclass(kw_only=True)
class ArgocdAutoSync(BaseModel):
    """The `ArgocdAutoSync` object."""

    prune: bool

    self_heal: bool

    state: ArgocdAutoSyncState

    paused: ArgocdPauseInfo | None = None
