# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_requirements_spec import ResourceRequirementsSpec


@dataclasses.dataclass(kw_only=True)
class HfKeyValueCacheCrdSpecResponse(BaseModel):
    """The `HfKeyValueCacheCrdSpecResponse` object."""

    image: str

    maxmemory: str | None = None

    maxmemory_policy: str | None = None

    resources: ResourceRequirementsSpec | None = None
