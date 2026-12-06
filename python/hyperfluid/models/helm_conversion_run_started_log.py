# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HelmConversionRunStartedLog(BaseModel):
    """The `HelmConversionRunStartedLog` object."""

    clone_secret_id: UUID

    deliver: bool

    engine: str
    """`openCode` (`claudeCode` in entries written before it was retired)."""

    harbor_id: UUID

    repository_id: UUID

    run_id: UUID

    inference_key_secret_id: UUID | None = None
    """Absent for a run on a model of the organization's gateway, which holds no key."""

    write_secret_id: UUID | None = None
