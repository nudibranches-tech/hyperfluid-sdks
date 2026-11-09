# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_link_kind import AirflowLinkKind, AirflowLinkKindLiteral


@dataclasses.dataclass(kw_only=True)
class AirflowInClusterLinkRequest(BaseModel):
    """One in-cluster egress grant: a service of `kind` named `name` in the
    environment's Harbor."""

    kind: AirflowLinkKind

    name: str
    """The target's name (its console slug) in the same Harbor."""


class AirflowInClusterLinkRequestParam(t.TypedDict):
    """The JSON of :class:`AirflowInClusterLinkRequest` as a dict, keyed by its JSON names: methods take either."""

    kind: AirflowLinkKind | AirflowLinkKindLiteral

    name: str
    """The target's name (its console slug) in the same Harbor."""
