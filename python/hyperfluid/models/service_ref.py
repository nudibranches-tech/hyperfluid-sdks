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

    uid: str | None = None
    """Immutable UID of the endpoint object this link was authorised for. The
    console stamps it for an `HfVirtualMachine` or `DevWorkstation` endpoint,
    so a later object that reuses the name never inherits the link
    (`EndpointReplaced`). Absent on a link created by hand: the operator then
    pins the UID it first resolves in `status.resolved*Uid`."""


class _ServiceRefParamRequired(t.TypedDict):
    kind: ServiceLinkKind | ServiceLinkKindLiteral

    name: str


class ServiceRefParam(_ServiceRefParamRequired, total=False):
    """The JSON of :class:`ServiceRef` as a dict, keyed by its JSON names: methods take either."""

    uid: str | None
    """Immutable UID of the endpoint object this link was authorised for. The
    console stamps it for an `HfVirtualMachine` or `DevWorkstation` endpoint,
    so a later object that reuses the name never inherits the link
    (`EndpointReplaced`). Absent on a link created by hand: the operator then
    pins the UID it first resolves in `status.resolved*Uid`."""
