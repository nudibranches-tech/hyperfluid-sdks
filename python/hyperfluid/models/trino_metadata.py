# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_introspection_failure import CatalogIntrospectionFailure
    from .trino_catalog import TrinoCatalog


@dataclasses.dataclass(kw_only=True)
class TrinoMetadata(BaseModel):
    """The `TrinoMetadata` object."""

    catalogs: list[TrinoCatalog]

    failed_catalogs: list[CatalogIntrospectionFailure] | None = None
    """The catalogs that could not be introspected, and why."""
