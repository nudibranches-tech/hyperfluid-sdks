# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_port_dto import EgressPortDto, EgressPortDtoParam


@dataclasses.dataclass(kw_only=True)
class EgressRuleDto(BaseModel):
    """The `EgressRuleDto` object."""

    cidr: str | None = None
    """An IPv4 or IPv6 CIDR outside the cluster's own ranges."""

    description: str | None = None

    host: str | None = None
    """`example.com`, `*.example.com` (one label) or `**.example.com` (any depth)."""

    ports: list[EgressPortDto] | None = None
    """Required: at least one entry. Each entry is one item of a list."""


class EgressRuleDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`EgressRuleDto` as a dict, keyed by its JSON names: methods take either."""

    cidr: str | None
    """An IPv4 or IPv6 CIDR outside the cluster's own ranges."""

    description: str | None

    host: str | None
    """`example.com`, `*.example.com` (one label) or `**.example.com` (any depth)."""

    ports: t.Sequence[EgressPortDto | EgressPortDtoParam] | None
    """Required: at least one entry. Each entry is one item of a list."""
