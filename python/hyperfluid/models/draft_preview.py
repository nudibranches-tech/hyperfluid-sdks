# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DraftPreview(BaseModel):
    """The live draft of a Change (owner decision 2026-11-30): the app the Builder runs in its Code
    session while it works, framed through the session's preview
    (`POST …/code/sessions/{id}/preview-authorize/{port}`, which only the session's owner, the
    person who started the run, may open). Labelled a draft: only Staging and Production run images
    the platform built."""

    code_session_id: UUID
    """The caller's Builder session of the Change: the Code session of their active run."""

    port: int
    """The port of the product's entry part (`yggdrasil.yaml`, the first `web` part): where the
    Builder keeps the app running."""

    ready: bool
    """The session's sandbox runs: the port can be asked whether it listens yet."""
