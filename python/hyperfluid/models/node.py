# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .node_kind import NodeKind
    from .part_kind import PartKind
    from .release_mode import ReleaseMode


@dataclasses.dataclass(kw_only=True)
class Node(BaseModel):
    """A node of the Tree as stored. The fields of the other kinds are absent."""

    created_at: datetime

    created_by: UUID

    harbor_id: UUID
    """The harbor of the catalog the node belongs to (ADR-0060 D12)."""

    id: UUID

    kind: NodeKind

    name: str

    organization_id: UUID

    slug: str

    spec_version: int
    """Product: the version of the Spec at the head; 0 before the first merge."""

    steward_required: bool
    """Once a steward was set, technical and code approvals never fall back to the owner."""

    updated_at: datetime

    indexed_sha: str | None = None
    """Product: the commit of `main` the index was last built from."""

    main_branch: str | None = None

    owner_group_id: UUID | None = None

    parent_id: UUID | None = None

    part_kind: PartKind | None = None

    part_path: str | None = None
    """Part: its directory in the repository."""

    release_mode: ReleaseMode | None = None

    repo_name: str | None = None
    """Product: the repository, created with the forge."""

    repo_path: str | None = None
    """Product: where the product sits in its repository (a monorepo has several)."""

    spec_hash: str | None = None

    steward_group_id: UUID | None = None
    """A group has none."""

    template: str | None = None
    """Product: the template it was created from; absent when it started from no template."""
