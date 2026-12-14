# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResolvedApproverCatalogAdminsVariant(BaseModel):
    """Any holder of `GroupUpdate` in the organization but the version's writers (`excluded`)."""

    excluded: list[UUID]

    type: t.Literal["catalog_admins"] = "catalog_admins"
