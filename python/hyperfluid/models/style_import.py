# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_style import CatalogStyle
    from .mapped_token import MappedToken


@dataclasses.dataclass(kw_only=True)
class StyleImport(BaseModel):
    """The `StyleImport` object."""

    mapped: list[MappedToken]

    style: CatalogStyle
