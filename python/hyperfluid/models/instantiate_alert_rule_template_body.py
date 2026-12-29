# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class InstantiateAlertRuleTemplateBody(BaseModel):
    """What a caller chooses when it instantiates a template."""

    resource_ref: str
    """The id of the watched resource: the Kafka service, stream connector,
    Flink deployment or database the template's kind names."""

    channel_ids: list[UUID] | None = None
    """Channels of the organization to deliver to. Empty or omitted: the
    organization's default routing."""

    critical_value: float | None | Unset = UNSET

    for_seconds: int | None | Unset = UNSET
    """The template's own duration when omitted."""

    resource_name: str | None | Unset = UNSET
    """Display name of the resource on the alert. The id when omitted."""

    warning_value: float | None | Unset = UNSET
    """Omit both tiers for the template's defaults. Setting one sets exactly the
    tiers given."""


class _InstantiateAlertRuleTemplateBodyParamRequired(t.TypedDict):
    resource_ref: str
    """The id of the watched resource: the Kafka service, stream connector,
    Flink deployment or database the template's kind names."""


class InstantiateAlertRuleTemplateBodyParam(
    _InstantiateAlertRuleTemplateBodyParamRequired, total=False
):
    """The JSON of :class:`InstantiateAlertRuleTemplateBody` as a dict, keyed by its JSON names: methods take either."""

    channel_ids: list[UUID]
    """Channels of the organization to deliver to. Empty or omitted: the
    organization's default routing."""

    critical_value: float | None

    for_seconds: int | None
    """The template's own duration when omitted."""

    resource_name: str | None
    """Display name of the resource on the alert. The id when omitted."""

    warning_value: float | None
    """Omit both tiers for the template's defaults. Setting one sets exactly the
    tiers given."""
