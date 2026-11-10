# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ExecuteActionRequest(BaseModel):
    """Body for `POST /ontology/action-types/{id}/execute` — the caller-supplied
    values, keyed by parameter `api_name`. `primary_key` identifies the target
    row and is required for `modify`/`delete` (ignored for `create`)."""

    parameters: dict[str, t.Any] | None = None
    """`parameter api_name -> value`. Each key must name a declared parameter."""

    primary_key: str | None | Unset = UNSET
    """Primary-key value of the row to modify/delete (rendered via the PK
    property's typed literal). Required for `modify`/`delete`."""


class ExecuteActionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ExecuteActionRequest` as a dict, keyed by its JSON names: methods take either."""

    parameters: dict[str, t.Any]
    """`parameter api_name -> value`. Each key must name a declared parameter."""

    primary_key: str | None
    """Primary-key value of the row to modify/delete (rendered via the PK
    property's typed literal). Required for `modify`/`delete`."""
