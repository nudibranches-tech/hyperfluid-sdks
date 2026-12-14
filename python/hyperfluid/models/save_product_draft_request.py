# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SaveProductDraftRequest(BaseModel):
    """What the workshop saves: the name it is listed by and its whole state."""

    form: dict[str, t.Any]
    """The workshop's state, as the console writes it: a JSON object, at most 256 KiB."""

    name: str | None = None
    """What the draft is listed by: the app's name once the Builder found one, else the need as
    the person wrote it. Empty while there is none."""


class _SaveProductDraftRequestParamRequired(t.TypedDict):
    form: dict[str, t.Any]
    """The workshop's state, as the console writes it: a JSON object, at most 256 KiB."""


class SaveProductDraftRequestParam(_SaveProductDraftRequestParamRequired, total=False):
    """The JSON of :class:`SaveProductDraftRequest` as a dict, keyed by its JSON names: methods take either."""

    name: str
    """What the draft is listed by: the app's name once the Builder found one, else the need as
    the person wrote it. Empty while there is none."""
