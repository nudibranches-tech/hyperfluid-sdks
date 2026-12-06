# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateApiKeyRequest(BaseModel):
    """The `CreateApiKeyRequest` object."""

    name: str

    expires_in_days: int | None | Unset = UNSET

    harbor_id: UUID | None | Unset = UNSET
    """The environment (harbor) the key is bound to, for the LLM token budgets
    (ADR-0084 D14). It must belong to the organization, is fixed at creation,
    and is REQUIRED once the organization has an environment-scoped token
    budget: an unbound key would otherwise be a way out of it. Absent on an
    organization with no such budget: the key counts under the
    `unassigned` environment."""

    max_llm_rpm: int | None | Unset = UNSET
    """Optional per-key inference rate ceilings (ADR-0040) — how much of the
    organization's own rate this key may use. Absent = no key-level ceiling;
    the org's ceiling and the platform policy still apply."""

    max_llm_tpm: int | None | Unset = UNSET

    scopes: list[str] | None = None


class _CreateApiKeyRequestParamRequired(t.TypedDict):
    name: str


class CreateApiKeyRequestParam(_CreateApiKeyRequestParamRequired, total=False):
    """The JSON of :class:`CreateApiKeyRequest` as a dict, keyed by its JSON names: methods take either."""

    expires_in_days: int | None

    harbor_id: UUID | None
    """The environment (harbor) the key is bound to, for the LLM token budgets
    (ADR-0084 D14). It must belong to the organization, is fixed at creation,
    and is REQUIRED once the organization has an environment-scoped token
    budget: an unbound key would otherwise be a way out of it. Absent on an
    organization with no such budget: the key counts under the
    `unassigned` environment."""

    max_llm_rpm: int | None
    """Optional per-key inference rate ceilings (ADR-0040) — how much of the
    organization's own rate this key may use. Absent = no key-level ceiling;
    the org's ceiling and the platform policy still apply."""

    max_llm_tpm: int | None

    scopes: list[str]
