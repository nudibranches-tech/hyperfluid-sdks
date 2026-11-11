# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .declared_extension import DeclaredExtension
    from .extension_status import ExtensionStatus


@dataclasses.dataclass(kw_only=True)
class ExtensionCatalogItem(BaseModel):
    """One catalog extension, as it applies to this instance."""

    available: bool
    """Whether this instance's engine offers it. `false` explains itself
    through `requires_engine`."""

    category: str
    """`geospatial`, `federation`, `ai`, `search`, `indexing`, `types`,
    `utilities`, `observability` or `security`."""

    depends_on: list[str]

    description: str

    name: str

    network_egress: bool
    """The extension opens outbound connections to hosts the tenant picks."""

    requires_restart: bool
    """Enabling it restarts the instances."""

    declared: DeclaredExtension | None = None

    requires_engine: str | None = None
    """Engine (image flavour) the extension ships in, when it is not the
    default one."""

    status: ExtensionStatus | None = None
