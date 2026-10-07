# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResourceOrigin(BaseModel):
    """The `ResourceOrigin` object."""

    deletion_protected: bool

    source_type: str
    """Extensible controller type: app_template, system, airflow, dagster, etc."""

    value: str
    """Installation name or system component identifier, not a display name."""
