# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerAppPodInfo(BaseModel):
    """The `ContainerAppPodInfo` object."""

    containers: list[str]
    """Every container this pod actually has, app container first then init
    containers in declared order (`pod_container_names`). The log-picker
    UI builds its options from here, not from the CRD's current spec, so
    an older or newer pod mid-rollout only ever offers containers it
    really has."""

    image: str
    """The main container's image reference as Kubernetes resolved it. May
    still be a tag rather than a digest. Empty until the container has
    reported a status."""

    name: str

    phase: str

    ready: bool

    restarts: int

    blocking_container: str | None = None
    """Name of the container `status_reason`/`status_message` describe, when
    it names an init container specifically (e.g. `Init:0/1` surfaces as
    "blocked on init container `bootstrap-oidc`" rather than a bare
    phase). `None` when the app has no init containers, every init
    container has already completed, or the pod is ready."""

    image_id: str | None = None
    """The digest this pod is actually running (`sha256:...`), read from the
    main container's live status. Absent while the container is still
    being created or pulled, or if the reported value carries no digest
    at all."""

    started_at: str | None = None

    starting: bool | None = None
    """True = still starting up (no readiness verdict yet, e.g.
    ContainerCreating / PodInitializing); False = container running but
    probe actively failing / unready; None when `ready == true`."""

    status_message: str | None = None
    """Longer human-readable explanation (waiting.message / prior-termination
    detail / Ready-condition message). None when `ready == true`."""

    status_reason: str | None = None
    """Short, machine-ish reason a non-ready instance is unhealthy, e.g.
    "ContainerCreating", "CrashLoopBackOff", "ImagePullBackOff",
    "ContainersNotReady". None when `ready == true`."""
