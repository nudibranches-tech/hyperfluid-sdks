# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RoleChangeRequest(BaseModel):
    """Permissions added to a custom role (ADR-0077 cycle 2, D-C2-15). Additions
    only: a role is live, so the keys reach every holder at the moment of apply."""

    add_permission_keys: list[str]
    """Catalog keys to add, 1 to 50, each once."""

    role_id: UUID


class RoleChangeRequestParam(t.TypedDict):
    """The JSON of :class:`RoleChangeRequest` as a dict, keyed by its JSON names: methods take either."""

    add_permission_keys: list[str]
    """Catalog keys to add, 1 to 50, each once."""

    role_id: UUID
