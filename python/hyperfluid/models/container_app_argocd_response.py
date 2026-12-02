# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_application_detail import ArgocdApplicationDetail
    from .argocd_unresolved_reason import ArgocdUnresolvedReason
    from .container_app_argocd_state import ContainerAppArgocdState


@dataclasses.dataclass(kw_only=True)
class ContainerAppArgocdResponse(BaseModel):
    """The `ContainerAppArgocdResponse` object."""

    state: ContainerAppArgocdState

    application: ArgocdApplicationDetail | None = None

    tracked_instance: str | None = None
    """Read from the ContainerApp CR, with no call to Argo CD."""

    unresolved_reason: ArgocdUnresolvedReason | None = None
