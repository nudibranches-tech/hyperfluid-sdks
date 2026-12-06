# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .investigation_resource_kind import InvestigationResourceKind


@dataclasses.dataclass(kw_only=True)
class ResourceRef(BaseModel):
    """The `ResourceRef` object."""

    harbor_slug: str

    id: UUID

    kind: InvestigationResourceKind

    name: str
