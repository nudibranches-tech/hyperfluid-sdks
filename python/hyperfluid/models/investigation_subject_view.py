# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvestigationSubjectView(BaseModel):
    """The `InvestigationSubjectView` object."""

    id: str

    kind: str

    name: str

    harbor_slug: str | None = None
    """The environment slug the resource lives in; absent for an organization
    subject."""
