# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .resource_spec import ResourceSpec


@dataclasses.dataclass(kw_only=True)
class ResourceRequirementsSpec(BaseModel):
    """Resource requests and limits for the container.

    `limits.cpu` is intentionally omitted from most defaults: an unset CPU limit
    avoids CPU throttling (the kernel CFS scheduler throttles containers that
    hit their quota even when the node has spare capacity). Set it only when you
    need hard isolation guarantees."""

    limits: ResourceSpec | None | Unset = UNSET

    requests: ResourceSpec | None | Unset = UNSET
