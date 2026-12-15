# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_pool_phase import UserPoolPhase


@dataclasses.dataclass(kw_only=True)
class UserPoolStatus(BaseModel):
    """The `UserPoolStatus` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "observed_generation": "observedGeneration",
        "pool_id": "poolId",
        "staff_client": "staffClient",
    }

    conditions: list[dict[str, t.Any]] | None = None

    host: str | None = None
    """The host the pool is served on, allocated once and never recomputed."""

    issuer: str | None = None

    observed_generation: int | None = None

    phase: UserPoolPhase | None = None

    pool_id: str | None = None
    """The facade's id for the pool, stable for its whole life."""

    restrictions: list[str] | None = None
    """Codes of the security rules the operator applied to the spec
    (`Restriction::code`), for the console to explain."""

    staff_client: str | None = None
    """The pool's client in the organization's realm, deleted once the staff
    connection leaves the spec."""
