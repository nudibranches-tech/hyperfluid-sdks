# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_repository_response import CatalogRepositoryResponse


@dataclasses.dataclass(kw_only=True)
class CatalogResponse(BaseModel):
    """The filtered catalog: repositories the caller may pull from."""

    repositories: list[CatalogRepositoryResponse]
