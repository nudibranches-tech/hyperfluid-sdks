# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .person_role import PersonRole


@dataclasses.dataclass(kw_only=True)
class ProductPerson(BaseModel):
    """A person of a product with every role they hold on it."""

    roles: list[PersonRole]

    user_id: UUID

    email: str | None = None
    """As the group lists it."""
