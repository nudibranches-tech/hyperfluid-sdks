# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .arch_database import ArchDatabase
    from .arch_link import ArchLink
    from .arch_part import ArchPart
    from .arch_resource import ArchResource
    from .arch_volume import ArchVolume
    from .migration_file import MigrationFile


@dataclasses.dataclass(kw_only=True)
class ArchitectureFacts(BaseModel):
    """The architecture at one commit."""

    commit_sha: str

    databases: list[ArchDatabase]

    issues: list[str]
    """What could not be read: shown, never a reason to hide the rest."""

    links: list[ArchLink]

    migrations: list[MigrationFile]
    """Every migration file, in the order the app applies them."""

    parts: list[ArchPart]

    resources: list[ArchResource]

    volumes: list[ArchVolume]
