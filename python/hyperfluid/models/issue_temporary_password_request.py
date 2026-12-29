# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class IssueTemporaryPasswordRequest(BaseModel):
    """The `IssueTemporaryPasswordRequest` object."""

    password_id: UUID
    """A random name the client gives this password, no secret: it tells it from
    another one of the same member, and gives up that one alone."""

    scram_verifier: str
    """What PostgreSQL stores for the password, never the password:
    `SCRAM-SHA-256$<iterations>:<salt>$<StoredKey>:<ServerKey>`, with a salt
    of 16 bytes and 4096 to 100000 iterations."""

    ttl_seconds: int | None | Unset = UNSET
    """How long it lasts. An hour when absent, or the organization's maximum
    when that is less."""


class _IssueTemporaryPasswordRequestParamRequired(t.TypedDict):
    password_id: UUID
    """A random name the client gives this password, no secret: it tells it from
    another one of the same member, and gives up that one alone."""

    scram_verifier: str
    """What PostgreSQL stores for the password, never the password:
    `SCRAM-SHA-256$<iterations>:<salt>$<StoredKey>:<ServerKey>`, with a salt
    of 16 bytes and 4096 to 100000 iterations."""


class IssueTemporaryPasswordRequestParam(
    _IssueTemporaryPasswordRequestParamRequired, total=False
):
    """The JSON of :class:`IssueTemporaryPasswordRequest` as a dict, keyed by its JSON names: methods take either."""

    ttl_seconds: int | None
    """How long it lasts. An hour when absent, or the organization's maximum
    when that is less."""
