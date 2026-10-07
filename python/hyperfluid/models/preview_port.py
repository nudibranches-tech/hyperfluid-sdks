# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PreviewPort(BaseModel):
    """One previewable port. `declared` and `detected` are independent: a declared
    port with nothing listening is still offered (the user may be about to start
    the dev server), and a detected port nobody declared is offered too."""

    declared: bool
    """In the workstation's `spec.preview.ports`."""

    detected: bool
    """Answering HTTP inside the pod right now, per `hf-ws-daemon`. Always
    `false` when the daemon is unreachable — the console cannot tell "not
    listening" from "cannot ask"."""

    port: int
