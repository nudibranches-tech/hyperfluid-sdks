# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .system_one_question import SystemOneQuestion, SystemOneQuestionParam


@dataclasses.dataclass(kw_only=True)
class SystemOneRequest(BaseModel):
    """TypeSafe's `SystemOneRequest`: named questions about one state."""

    questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam]
    """Question name → question, asked and answered in this order."""

    state: t.Any
    """A string, or an object or array sent to the model as its JSON text."""

    assets: t.Any = None
    """Not supported: a request carrying assets is refused."""

    model: str | None | Unset = UNSET
    """Required on the org-scoped surface; ignored on per-model routes."""


class _SystemOneRequestParamRequired(t.TypedDict):
    questions: t.Mapping[str, SystemOneQuestion | SystemOneQuestionParam]
    """Question name → question, asked and answered in this order."""

    state: t.Any
    """A string, or an object or array sent to the model as its JSON text."""


class SystemOneRequestParam(_SystemOneRequestParamRequired, total=False):
    """The JSON of :class:`SystemOneRequest` as a dict, keyed by its JSON names: methods take either."""

    assets: t.Any
    """Not supported: a request carrying assets is refused."""

    model: str | None
    """Required on the org-scoped surface; ignored on per-model routes."""
