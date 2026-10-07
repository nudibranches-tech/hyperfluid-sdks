# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_model import CatalogModel


@dataclasses.dataclass(kw_only=True)
class ModelCatalogResponse(BaseModel):
    """The `ModelCatalogResponse` object."""

    models: list[CatalogModel]

    total: int

    vendors: list[str]
