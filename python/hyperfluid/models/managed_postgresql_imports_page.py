# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .managed_postgresql_import_response import ManagedPostgresqlImportResponse


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportsPage(BaseModel):
    """The `ManagedPostgresqlImportsPage` object."""

    data: list[ManagedPostgresqlImportResponse]

    limit: int

    page: int

    total: int
