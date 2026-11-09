# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_spec import ResourceSpec, ResourceSpecParam


@dataclasses.dataclass(kw_only=True)
class ResourceRequirementsSpec(BaseModel):
    """Resource requests and limits for the container.

    `limits.cpu` is intentionally omitted from most defaults: an unset CPU limit
    avoids CPU throttling (the kernel CFS scheduler throttles containers that
    hit their quota even when the node has spare capacity). Set it only when you
    need hard isolation guarantees."""

    limits: ResourceSpec | None = None

    requests: ResourceSpec | None = None


class ResourceRequirementsSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`ResourceRequirementsSpec` as a dict, keyed by its JSON names: methods take either."""

    limits: ResourceSpec | ResourceSpecParam | None

    requests: ResourceSpec | ResourceSpecParam | None
