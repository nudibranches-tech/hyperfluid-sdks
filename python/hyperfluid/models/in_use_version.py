# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .version_facts import VersionFacts


@dataclasses.dataclass(kw_only=True)
class InUseVersion(BaseModel):
    """The version Production runs, as the rules compared against it."""

    commit_sha: str

    facts: VersionFacts

    release_id: UUID
