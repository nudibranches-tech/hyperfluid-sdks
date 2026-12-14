# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_pool_phase import UserPoolPhase


@dataclasses.dataclass(kw_only=True)
class UserPoolClientStatus(BaseModel):
    """The `UserPoolClientStatus` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "client_id": "clientId",
        "observed_generation": "observedGeneration",
        "pool_id": "poolId",
        "secret_name": "secretName",
        "secret_rotation": "secretRotation",
    }

    client_id: str | None = None

    conditions: list[dict[str, t.Any]] | None = None

    observed_generation: int | None = None

    phase: UserPoolPhase | None = None

    pool_id: str | None = None
    """Facade id of the pool `client_id` is registered in. A client whose
    `poolRef` moved is unregistered from this pool first."""

    secret_name: str | None = None
    """Secret in the same namespace holding `client_id`, `client_secret` and
    `issuer` (Confidential and Machine only)."""

    secret_rotation: str | None = None
    """The `ROTATE_SECRET_ANNOTATION` value the current secret answers."""
