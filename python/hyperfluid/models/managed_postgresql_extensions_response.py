# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .extension_catalog_item import ExtensionCatalogItem
    from .extension_status import ExtensionStatus


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlExtensionsResponse(BaseModel):
    """The `ManagedPostgresqlExtensionsResponse` object."""

    engine: str
    """The instance's engine: `postgresql`, `postgis` or `timescaledb`."""

    extensions: list[ExtensionCatalogItem]
    """The whole catalog, in a stable order, each entry joined with this
    instance's declaration and observed state."""

    uncatalogued: list[ExtensionStatus]
    """Observed entries that are not in the catalog (a manifest applied to the
    cluster named something the platform does not offer). Always `failed`."""
