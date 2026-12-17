# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_import_container_logs import (
        ManagedPostgresqlImportContainerLogs,
    )


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportLogsResponse(BaseModel):
    """The `ManagedPostgresqlImportLogsResponse` object."""

    containers: list[ManagedPostgresqlImportContainerLogs]
    """`fetch` first, then `restore`."""

    pod_name: str | None = None
    """The import pod, absent while the Job has no pod or once it was reaped."""
