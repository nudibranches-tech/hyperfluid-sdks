# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowEgressRequest(BaseModel):
    """Egress an environment's head and tasks are granted **on top of** the fixed
    platform baseline (DNS, the API server, the object store): the egress lists
    of the environment to attach. No host is named here."""

    allowlists: list[str] | None = None
    """Names of the environment's egress lists to attach."""


class NextflowEgressRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`NextflowEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str]
    """Names of the environment's egress lists to attach."""
