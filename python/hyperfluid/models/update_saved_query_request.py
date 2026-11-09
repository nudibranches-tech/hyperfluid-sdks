# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateSavedQueryRequest(BaseModel):
    """The `UpdateSavedQueryRequest` object."""

    alert_on_failure: bool | None | Unset = UNSET
    """Omitted leaves the alert choice unchanged."""

    description: str | None | Unset = UNSET

    schedule: str | None | Unset = UNSET
    """Absent = keep the current schedule; `null` = unschedule the query;
    a string = replace the cron.

    This is a double option on purpose. With a plain `Option<String>` serde
    folds "absent" and "explicit null" together, and the repository's
    `.or(current)` fallback then writes the old cron back — which left no
    request at all that could stop a scheduled query."""

    service_account_id: UUID | None | Unset = UNSET
    """Absent = keep the current account; a value = reassign the schedule to
    it. Deliberately *not* a double option: there is no request that
    detaches an account while leaving the schedule active, because that
    would be a schedule nothing can authorize. Clearing the `schedule`
    clears this alongside it."""

    sql_text: str | None | Unset = UNSET

    suspended: bool | None | Unset = UNSET
    """Omitted leaves suspended state unchanged. `Some(false)` (an explicit
    resume) with no schedule text change also recomputes `next_run_at`
    fresh from now, rather than firing immediately on a stale, long-past
    value."""

    tags: list[str] | None | Unset = UNSET

    title: str | None | Unset = UNSET

    visibility: str | None | Unset = UNSET


class UpdateSavedQueryRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateSavedQueryRequest` as a dict, keyed by its JSON names: methods take either."""

    alert_on_failure: bool | None
    """Omitted leaves the alert choice unchanged."""

    description: str | None

    schedule: str | None
    """Absent = keep the current schedule; `null` = unschedule the query;
    a string = replace the cron.

    This is a double option on purpose. With a plain `Option<String>` serde
    folds "absent" and "explicit null" together, and the repository's
    `.or(current)` fallback then writes the old cron back — which left no
    request at all that could stop a scheduled query."""

    service_account_id: UUID | None
    """Absent = keep the current account; a value = reassign the schedule to
    it. Deliberately *not* a double option: there is no request that
    detaches an account while leaving the schedule active, because that
    would be a schedule nothing can authorize. Clearing the `schedule`
    clears this alongside it."""

    sql_text: str | None

    suspended: bool | None
    """Omitted leaves suspended state unchanged. `Some(false)` (an explicit
    resume) with no schedule text change also recomputes `next_run_at`
    fresh from now, rather than firing immediately on a stale, long-past
    value."""

    tags: list[str] | None

    title: str | None

    visibility: str | None
