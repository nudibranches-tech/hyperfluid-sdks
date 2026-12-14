# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .draft_answer import DraftAnswer, DraftAnswerParam
    from .draft_focus import DraftFocus, DraftFocusParam
    from .draft_spec import DraftSpec, DraftSpecParam
    from .file_summary import FileSummary, FileSummaryParam


@dataclasses.dataclass(kw_only=True)
class DraftRequest(BaseModel):
    """What the browser sends to draft a Spec."""

    sentence: str
    """What the person wants, in their words (at most 4000 characters)."""

    answers: t.Sequence[DraftAnswer | DraftAnswerParam] | None = None
    """What the person answered to the questions of the first draft, and anything they added."""

    current: DraftSpec | DraftSpecParam | None | Unset = UNSET

    file: FileSummary | FileSummaryParam | None | Unset = UNSET

    focus: DraftFocus | DraftFocusParam | None | Unset = UNSET

    name: str | None | Unset = UNSET
    """The product's name, when they gave one."""

    parent_id: UUID | None | Unset = UNSET
    """The group the product goes in."""


class _DraftRequestParamRequired(t.TypedDict):
    sentence: str
    """What the person wants, in their words (at most 4000 characters)."""


class DraftRequestParam(_DraftRequestParamRequired, total=False):
    """The JSON of :class:`DraftRequest` as a dict, keyed by its JSON names: methods take either."""

    answers: t.Sequence[DraftAnswer | DraftAnswerParam]
    """What the person answered to the questions of the first draft, and anything they added."""

    current: DraftSpec | DraftSpecParam | None

    file: FileSummary | FileSummaryParam | None

    focus: DraftFocus | DraftFocusParam | None

    name: str | None
    """The product's name, when they gave one."""

    parent_id: UUID | None
    """The group the product goes in."""
