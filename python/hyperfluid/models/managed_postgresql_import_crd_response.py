# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_import_compression import (
        ManagedPostgresqlImportCompression,
    )
    from .managed_postgresql_import_condition import ManagedPostgresqlImportCondition
    from .managed_postgresql_import_format import ManagedPostgresqlImportFormat
    from .managed_postgresql_import_phase import ManagedPostgresqlImportPhase


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportCrdResponse(BaseModel):
    """The `ManagedPostgresqlImportCrdResponse` object."""

    bucket_name: str

    cluster_name: str

    compression: ManagedPostgresqlImportCompression

    conditions: list[ManagedPostgresqlImportCondition]

    file_name: str

    format: ManagedPostgresqlImportFormat

    object_key: str

    size_bytes: int

    user_name: str

    completed_at: str | None = None

    error: str | None = None

    error_code: str | None = None

    job_name: str | None = None

    phase: ManagedPostgresqlImportPhase | None = None

    started_at: str | None = None
