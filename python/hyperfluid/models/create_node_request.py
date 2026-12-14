# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .new_owner_team import NewOwnerTeam, NewOwnerTeamParam
    from .node_kind import NodeKind, NodeKindLiteral
    from .node_seed import NodeSeed, NodeSeedParam
    from .seed_from import SeedFrom, SeedFromLiteral


@dataclasses.dataclass(kw_only=True)
class CreateNodeRequest(BaseModel):
    """Creates a group or a product; a part is declared in the repository, not created here."""

    kind: NodeKind | NodeKindLiteral

    name: str

    slug: str

    new_owner_team: NewOwnerTeam | NewOwnerTeamParam | None | Unset = UNSET

    owner_group_id: UUID | None | Unset = UNSET
    """The team that owns it, one of the caller's. Exactly one of this and `new_owner_team`."""

    parent_id: UUID | None | Unset = UNSET
    """The group to put it in; absent for the root."""

    seed: NodeSeed | NodeSeedParam | None | Unset = UNSET

    start_from: SeedFrom | SeedFromLiteral | None | Unset = UNSET

    steward_group_id: UUID | None | Unset = UNSET
    """A product's steward; a group has none."""


class _CreateNodeRequestParamRequired(t.TypedDict):
    kind: NodeKind | NodeKindLiteral

    name: str

    slug: str


class CreateNodeRequestParam(_CreateNodeRequestParamRequired, total=False):
    """The JSON of :class:`CreateNodeRequest` as a dict, keyed by its JSON names: methods take either."""

    new_owner_team: NewOwnerTeam | NewOwnerTeamParam | None

    owner_group_id: UUID | None
    """The team that owns it, one of the caller's. Exactly one of this and `new_owner_team`."""

    parent_id: UUID | None
    """The group to put it in; absent for the root."""

    seed: NodeSeed | NodeSeedParam | None

    start_from: SeedFrom | SeedFromLiteral | None

    steward_group_id: UUID | None
    """A product's steward; a group has none."""
