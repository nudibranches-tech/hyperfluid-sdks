# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .investigation_subject import InvestigationSubject, InvestigationSubjectParam
    from .log_view import LogView, LogViewParam
    from .selected_log_line import SelectedLogLine, SelectedLogLineParam


@dataclasses.dataclass(kw_only=True)
class CreateLogInvestigationRequest(BaseModel):
    """The `CreateLogInvestigationRequest` object."""

    lines: t.Sequence[SelectedLogLine | SelectedLogLineParam]
    """1 to 50 lines, at most 2000 characters each."""

    subject: InvestigationSubject | InvestigationSubjectParam

    view: LogView | LogViewParam

    model: str | None | Unset = UNSET
    """`sapience-logs` (the default) or `sapience-logs@next`; anything else is
    refused with `MODEL_NOT_ALLOWED_FOR_LOGS`."""

    question: str | None | Unset = UNSET
    """At most 2000 characters."""


class _CreateLogInvestigationRequestParamRequired(t.TypedDict):
    lines: t.Sequence[SelectedLogLine | SelectedLogLineParam]
    """1 to 50 lines, at most 2000 characters each."""

    subject: InvestigationSubject | InvestigationSubjectParam

    view: LogView | LogViewParam


class CreateLogInvestigationRequestParam(
    _CreateLogInvestigationRequestParamRequired, total=False
):
    """The JSON of :class:`CreateLogInvestigationRequest` as a dict, keyed by its JSON names: methods take either."""

    model: str | None
    """`sapience-logs` (the default) or `sapience-logs@next`; anything else is
    refused with `MODEL_NOT_ALLOWED_FOR_LOGS`."""

    question: str | None
    """At most 2000 characters."""
