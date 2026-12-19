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

    data_tags: list[str] | None | Unset = UNSET
    """Data tags bound to the key (ADR-0098), for example `sante`: every call
    made with the key is served only by sites that meet what the tag
    requires. Each matches `^[a-z0-9][a-z0-9-]{0,31}$`, at most 8. Needs
    the `api_key:set_data_tags` permission (403 without it). Whether a tag
    exists is the gateway's to say: an unknown tag answers
    `400 unknown_data_tag` on the first call. Absent or empty: no tag."""

    default_lane: str | None | Unset = UNSET
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none."""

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

    month_tokens: int | None | Unset = UNSET
    """Tokens the key may count per calendar month. Same rules as
    `slot_tokens`."""

    off_peak_only: bool | None | Unset = UNSET
    """Refuse the key outside the off-peak windows."""

    personal: bool | None | Unset = UNSET
    """A personal key acts for the user creating it: its traffic also counts
    against their user token budget. `false`: an organization key, for an
    application, limited on its own, which needs
    `api_key:create_organization_key`. Absent: personal for a user, organization
    for a service account (which cannot hold a personal key)."""

    scopes: list[str] | None = None

    slot_tokens: int | None | Unset = UNSET
    """Tokens an organization key may count per 2h slot, stored as the
    organization's own `api_key` budget (ADR-0084). Positive, not above the
    contract, its environment's budget nor the organization budget. Refused
    on a personal key, which draws on its owner's user limit."""


class _CreateApiKeyRequestParamRequired(t.TypedDict):
    name: str


class CreateApiKeyRequestParam(_CreateApiKeyRequestParamRequired, total=False):
    """The JSON of :class:`CreateApiKeyRequest` as a dict, keyed by its JSON names: methods take either."""

    data_tags: list[str] | None
    """Data tags bound to the key (ADR-0098), for example `sante`: every call
    made with the key is served only by sites that meet what the tag
    requires. Each matches `^[a-z0-9][a-z0-9-]{0,31}$`, at most 8. Needs
    the `api_key:set_data_tags` permission (403 without it). Whether a tag
    exists is the gateway's to say: an unknown tag answers
    `400 unknown_data_tag` on the first call. Absent or empty: no tag."""

    default_lane: str | None
    """The lane (`interactive` or `batch`) the key's calls take when the call
    names none."""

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

    month_tokens: int | None
    """Tokens the key may count per calendar month. Same rules as
    `slot_tokens`."""

    off_peak_only: bool | None
    """Refuse the key outside the off-peak windows."""

    personal: bool | None
    """A personal key acts for the user creating it: its traffic also counts
    against their user token budget. `false`: an organization key, for an
    application, limited on its own, which needs
    `api_key:create_organization_key`. Absent: personal for a user, organization
    for a service account (which cannot hold a personal key)."""

    scopes: list[str]

    slot_tokens: int | None
    """Tokens an organization key may count per 2h slot, stored as the
    organization's own `api_key` budget (ADR-0084). Positive, not above the
    contract, its environment's budget nor the organization budget. Refused
    on a personal key, which draws on its owner's user limit."""
