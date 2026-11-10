# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchModelServingRequest(BaseModel):
    """The `PatchModelServingRequest` object."""

    enabled: bool | None | Unset = UNSET
    """Start (`true`) or stop (`false`) the workload (#3712).

    Stopping releases the GPUs and keeps the resource listed, inspectable
    and deletable. Starting re-runs the FULL admission preflight — a
    workload the platform stopped for going over budget cannot be started
    back into that state by flipping a flag."""

    replicas: int | None | Unset = UNSET
    """Target replica count for scaling"""


class PatchModelServingRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchModelServingRequest` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool | None
    """Start (`true`) or stop (`false`) the workload (#3712).

    Stopping releases the GPUs and keeps the resource listed, inspectable
    and deletable. Starting re-runs the FULL admission preflight — a
    workload the platform stopped for going over budget cannot be started
    back into that state by flipping a flag."""

    replicas: int | None
    """Target replica count for scaling"""
