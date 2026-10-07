# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .resource_requirements_spec import ResourceRequirementsSpec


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

    resources: ResourceRequirementsSpec | None | Unset = UNSET

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""
