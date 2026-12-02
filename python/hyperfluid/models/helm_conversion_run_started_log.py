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
    """`claudeCode` or `openCode`."""

    harbor_id: UUID

    inference_key_secret_id: UUID

    repository_id: UUID

    run_id: UUID

    write_secret_id: UUID | None = None
