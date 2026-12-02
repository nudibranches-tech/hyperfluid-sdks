# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_field_change import ArgocdFieldChange


@dataclasses.dataclass(kw_only=True)
class ArgocdResourceDiff(BaseModel):
    """The `ArgocdResourceDiff` object."""

    changes: list[ArgocdFieldChange]

    group: str

    kind: str

    name: str

    namespace: str

    secret: bool
    """A Secret: it differs, and nothing of it is shown."""

    truncated: bool
    """The resource has more changes than were kept."""

    container_app_id: UUID | None = None
