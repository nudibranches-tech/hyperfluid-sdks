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
class PatchHfKeyValueCacheCrdRequestBody(BaseModel):
    """The `PatchHfKeyValueCacheCrdRequestBody` object."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not in CRD)."""

    image: str | None | Unset = UNSET
    """Valkey container image."""

    maxmemory: str | None | Unset = UNSET
    """Valkey maxmemory setting."""

    maxmemory_policy: str | None | Unset = UNSET
    """Valkey eviction policy."""

    resources: (
        ResourceRequirementsSpec | ResourceRequirementsSpecParam | None | Unset
    ) = UNSET

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not in CRD)."""


class PatchHfKeyValueCacheCrdRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchHfKeyValueCacheCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only, not in CRD)."""

    image: str | None
    """Valkey container image."""

    maxmemory: str | None
    """Valkey maxmemory setting."""

    maxmemory_policy: str | None
    """Valkey eviction policy."""

    resources: ResourceRequirementsSpec | ResourceRequirementsSpecParam | None

    tags: list[str] | None
    """User-defined tags (DB-only, not in CRD)."""
