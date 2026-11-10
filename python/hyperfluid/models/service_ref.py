# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_kind import ServiceLinkKind, ServiceLinkKindLiteral


@dataclasses.dataclass(kw_only=True)
class ServiceRef(BaseModel):
    """One endpoint of a link: a service of a known kind, referenced by name within
    the harbor namespace the link lives in (both endpoints live there)."""

    kind: ServiceLinkKind

    name: str


class ServiceRefParam(t.TypedDict):
    """The JSON of :class:`ServiceRef` as a dict, keyed by its JSON names: methods take either."""

    kind: ServiceLinkKind | ServiceLinkKindLiteral

    name: str
