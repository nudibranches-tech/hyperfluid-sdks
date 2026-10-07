# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ContainerRow(BaseModel):
    """A single scanned container in a `WorkloadDetail`."""

    container: str

    image_ref: str

    init_container: bool

    pod: str

    pod_phase: str

    ready: bool

    restart_count: int

    image_digest: str | None = None

    last_termination_exit_code: int | None = None

    last_termination_reason: str | None = None

    node: str | None = None

    pod_reason: str | None = None

    runtime_class: str | None = None

    waiting_reason: str | None = None
