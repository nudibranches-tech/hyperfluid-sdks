# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowTaskQuotaRequest(BaseModel):
    """Ceiling on the task namespace. `None` fields resolve to the platform
    defaults."""

    cpu: str | None = None

    max_pods: int | None = None

    memory: str | None = None


class NextflowTaskQuotaRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`NextflowTaskQuotaRequest` as a dict, keyed by its JSON names: methods take either."""

    cpu: str | None

    max_pods: int | None

    memory: str | None
