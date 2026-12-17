# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportContainerLogs(BaseModel):
    """The log lines of one container of the import pod."""

    container: str
    """`fetch` (download and pre-flight checks) or `restore` (psql / pg_restore)."""

    lines: list[str]
