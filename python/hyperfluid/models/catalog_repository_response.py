# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CatalogRepositoryResponse(BaseModel):
    """One catalog repository entry, already filtered to a project the caller can
    pull from."""

    harbor: str
    """The `<harbor-slug>` segment (the harbor this repo lives under)."""

    image: str
    """The `<image>` segment (the repo name within the project)."""

    project: str
    """The `<project-name>` segment (the logical project this repo lives under)."""

    repository: str
    """Full repository path `<harbor-slug>/<project-name>/<image>` (the org is
    in the registry Host, not the path — ADR-0014 §Scoping amendment)."""
