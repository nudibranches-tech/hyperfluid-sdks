# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnvironmentClassifiedLog(BaseModel):
    """An environment was labelled, or its discoverability changed (ADR-0077
    cycle 2, B22). The label is organizational metadata, never a guess."""

    changed_by: str
    """`user:<id>` or `service_account:<id>` of whoever made the change."""

    discoverable: bool

    harbor_id: UUID

    organization_id: UUID

    previous_discoverable: bool

    classification: str | None = None
    """The label after, absent when it was cleared."""

    previous_classification: str | None = None
    """The label before (`production`, `staging`, `development`, `regulated`),
    absent when the environment was unlabelled."""
