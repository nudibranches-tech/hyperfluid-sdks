# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftPreview(BaseModel):
    """The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in the
    caller's own Builder workstation while it works, framed through the workstation preview
    (`/api/dev/workstations/{id}/preview-authorize/{port}`, owner-scoped). Labelled a draft: only
    Staging and Production run images the platform built."""

    port: int
    """The port of the product's entry part (`yggdrasil.yaml`, the first `web` part): where the
    Builder keeps the app running."""

    ready: bool
    """The workstation runs: the port can be asked whether it listens yet."""

    workstation_id: UUID
    """The caller's Builder workstation of the product."""
