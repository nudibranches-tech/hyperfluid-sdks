# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateSavedQueryRequest(BaseModel):
    """The `CreateSavedQueryRequest` object."""

    data_dock_id: UUID

    sql_text: str

    title: str

    alert_on_failure: bool | None | Unset = UNSET
    """Whether the schedule gets its default "keeps failing" alert rule.
    Omitted means yes."""

    description: str | None | Unset = UNSET

    schedule: str | None | Unset = UNSET
    """Cron expression. Omitted or `null` means the query only runs on demand."""

    service_account_id: UUID | None | Unset = UNSET
    """The service account the schedule runs as. Required whenever `schedule`
    is set, ignored otherwise — an on-demand query runs on its caller's own
    token and needs no standing identity."""

    tags: list[str] | None | Unset = UNSET

    visibility: str | None | Unset = UNSET


class _CreateSavedQueryRequestParamRequired(t.TypedDict):
    data_dock_id: UUID

    sql_text: str

    title: str


class CreateSavedQueryRequestParam(_CreateSavedQueryRequestParamRequired, total=False):
    """The JSON of :class:`CreateSavedQueryRequest` as a dict, keyed by its JSON names: methods take either."""

    alert_on_failure: bool | None
    """Whether the schedule gets its default "keeps failing" alert rule.
    Omitted means yes."""

    description: str | None

    schedule: str | None
    """Cron expression. Omitted or `null` means the query only runs on demand."""

    service_account_id: UUID | None
    """The service account the schedule runs as. Required whenever `schedule`
    is set, ignored otherwise — an on-demand query runs on its caller's own
    token and needs no standing identity."""

    tags: list[str] | None

    visibility: str | None
