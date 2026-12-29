# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .comparator import Comparator, ComparatorLiteral
    from .resource_kind import ResourceKind, ResourceKindLiteral


@dataclasses.dataclass(kw_only=True)
class AlertRuleBody(BaseModel):
    """Write payload; maps 1:1 to `AlertRuleInput`."""

    comparator: Comparator | ComparatorLiteral

    panel_id: str
    """Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET
    /alertable-panels`."""

    resource_kind: ResourceKind | ResourceKindLiteral

    resource_name: str

    resource_ref: str
    """The console-side identity of the watched resource — the same value the
    Monitoring page resolves to a `MonitoringTarget` for this kind."""

    channel_ids: list[UUID] | None | Unset = UNSET
    """Notification channels of the organization this rule delivers to.
    Omitted: unchanged on update, none on create. `[]`: the rule follows
    its signal's routing again."""

    critical_value: float | None | Unset = UNSET

    enabled: bool | None = None

    for_seconds: int | None = None
    """Mirrors the column's own default: vmalert-style rules are usually left
    at five minutes unless a customer has a reason to tighten or loosen it."""

    warning_value: float | None | Unset = UNSET


class _AlertRuleBodyParamRequired(t.TypedDict):
    comparator: Comparator | ComparatorLiteral

    panel_id: str
    """Id of the panel in the catalog, e.g. `trino_queued_queries`. The list comes from `GET
    /alertable-panels`."""

    resource_kind: ResourceKind | ResourceKindLiteral

    resource_name: str

    resource_ref: str
    """The console-side identity of the watched resource — the same value the
    Monitoring page resolves to a `MonitoringTarget` for this kind."""


class AlertRuleBodyParam(_AlertRuleBodyParamRequired, total=False):
    """The JSON of :class:`AlertRuleBody` as a dict, keyed by its JSON names: methods take either."""

    channel_ids: list[UUID] | None
    """Notification channels of the organization this rule delivers to.
    Omitted: unchanged on update, none on create. `[]`: the rule follows
    its signal's routing again."""

    critical_value: float | None

    enabled: bool

    for_seconds: int
    """Mirrors the column's own default: vmalert-style rules are usually left
    at five minutes unless a customer has a reason to tighten or loosen it."""

    warning_value: float | None
