# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .resource_requirements_spec import (
        ResourceRequirementsSpec,
        ResourceRequirementsSpecParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateHfKeyValueCacheCrdRequestBody(BaseModel):
    """The `CreateHfKeyValueCacheCrdRequestBody` object."""

    name: str
    """Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    with a letter or digit, only letters/digits/hyphens in between."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    image: str | None | Unset = UNSET
    """Valkey container image. Omit to track the platform default, which is
    resolved at reconcile time — do NOT materialise it here, or the value is
    persisted into the CRD spec and frozen (see CLAUDE.md)."""

    maxmemory: str | None | Unset = UNSET
    """Valkey maxmemory setting (e.g. "256mb")."""

    maxmemory_policy: str | None | Unset = UNSET
    """Valkey eviction policy."""

    port_forward: bool | None | Unset = UNSET
    """Port forwarding (ADR-0062): `true` lets principals holding
    `hf_key_value_cache:port_forward` on this cache open tunnels to its
    port with `hfctl port-forward cache/<name> 6379`. Omit, or `false`, to
    keep it off (it is never defaulted). `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform administrator keeps the
    `key_value_caches_port_forward` rule off."""

    resources: (
        ResourceRequirementsSpec | ResourceRequirementsSpecParam | None | Unset
    ) = UNSET

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""


class _CreateHfKeyValueCacheCrdRequestBodyParamRequired(t.TypedDict):
    name: str
    """Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    with a letter or digit, only letters/digits/hyphens in between."""


class CreateHfKeyValueCacheCrdRequestBodyParam(
    _CreateHfKeyValueCacheCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateHfKeyValueCacheCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only)."""

    image: str | None
    """Valkey container image. Omit to track the platform default, which is
    resolved at reconcile time — do NOT materialise it here, or the value is
    persisted into the CRD spec and frozen (see CLAUDE.md)."""

    maxmemory: str | None
    """Valkey maxmemory setting (e.g. "256mb")."""

    maxmemory_policy: str | None
    """Valkey eviction policy."""

    port_forward: bool | None
    """Port forwarding (ADR-0062): `true` lets principals holding
    `hf_key_value_cache:port_forward` on this cache open tunnels to its
    port with `hfctl port-forward cache/<name> 6379`. Omit, or `false`, to
    keep it off (it is never defaulted). `true` is refused with 403
    `PORT_FORWARD_DISABLED` while the platform administrator keeps the
    `key_value_caches_port_forward` rule off."""

    resources: ResourceRequirementsSpec | ResourceRequirementsSpecParam | None

    tags: list[str]
    """User-defined tags (DB-only)."""
