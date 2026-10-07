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
    """The catalogs that could not be introspected, and why.

    Introspection is one query per catalog and one catalog is one external
    system, so a single unreachable connector used to fail the entire call
    and leave the schema browser with nothing (#4331). Failures land here
    instead: every catalog that answered is still returned, and the ones
    that did not are *named* rather than silently absent — a catalog missing
    from `catalogs` with nothing in this list genuinely has no content."""
