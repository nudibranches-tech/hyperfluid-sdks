# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .plan_doc import PlanDoc, PlanDocParam


@dataclasses.dataclass(kw_only=True)
class EditPlanRequest(BaseModel):
    """The `EditPlanRequest` object."""

    doc: PlanDoc | PlanDocParam

    expected_hash: str
    """The hash of the Plan the caller edited: a Plan that moved since is 409 `plan_stale`."""


class EditPlanRequestParam(t.TypedDict):
    """The JSON of :class:`EditPlanRequest` as a dict, keyed by its JSON names: methods take either."""

    doc: PlanDoc | PlanDocParam

    expected_hash: str
    """The hash of the Plan the caller edited: a Plan that moved since is 409 `plan_stale`."""
